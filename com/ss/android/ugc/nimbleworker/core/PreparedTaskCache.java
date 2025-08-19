package com.ss.android.ugc.nimbleworker.core;

import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.core.task.CacheWrapper;
import com.ss.android.ugc.nimbleworker.scheduler.serial.SerialControl;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.PriorityBlockingQueue;

/* loaded from: classes21.dex */
public final class PreparedTaskCache {
    public static final Comparator<CacheWrapper> comparator = new Comparator<CacheWrapper>() { // from class: com.ss.android.ugc.nimbleworker.core.PreparedTaskCache.1
        @Override // java.util.Comparator
        public int compare(CacheWrapper cacheWrapper, CacheWrapper cacheWrapper2) {
            int iCompare = Integer.compare(cacheWrapper.getPriority(), cacheWrapper2.getPriority());
            if (iCompare == 0) {
                int order = cacheWrapper.getOrder();
                int order2 = cacheWrapper2.getOrder();
                if (order == order2) {
                    int index = cacheWrapper.getIndex();
                    int index2 = cacheWrapper2.getIndex();
                    if (index < 0) {
                        if (index2 >= 0) {
                            return 1;
                        }
                    } else if (index2 < 0) {
                        return -1;
                    }
                    return Integer.compare(index, index2);
                }
                return order - order2;
            }
            return iCompare;
        }
    };
    public static final Comparator<CacheWrapper> delayComparator = new Comparator<CacheWrapper>() { // from class: com.ss.android.ugc.nimbleworker.core.PreparedTaskCache.2
        @Override // java.util.Comparator
        public int compare(CacheWrapper cacheWrapper, CacheWrapper cacheWrapper2) {
            return Long.compare(cacheWrapper.getStartNanoTime(), cacheWrapper2.getStartNanoTime());
        }
    };
    public static final Checker<CacheWrapper> waitChecker = new Checker<CacheWrapper>() { // from class: com.ss.android.ugc.nimbleworker.core.PreparedTaskCache.3
        @Override // com.ss.android.ugc.nimbleworker.core.PreparedTaskCache.Checker
        public long check(CacheWrapper cacheWrapper) {
            if ((cacheWrapper.getState() & 3) > 0) {
                if (cacheWrapper.getStartNanoTime() > System.nanoTime()) {
                    return 1L;
                }
                return 0L;
            }
            return -1L;
        }
    };
    public final ScheduleContext context;
    public final EnumMap<ScheduleType, PriorityList<CacheWrapper>> queues = new EnumMap<>(ScheduleType.class);

    public interface Checker<T> {
        long check(T t2);
    }

    public interface Selector<T> {
        boolean select(T t2);
    }

    public static class PriorityList<T extends CacheWrapper> {
        public List<T> arrayList;
        public PriorityBlockingQueue<T> delayList;
        public List<T> waitingList;

        private T getFromDelayList() {
            T tPoll;
            if (this.delayList == null) {
                return null;
            }
            do {
                try {
                    tPoll = this.delayList.poll();
                    if (tPoll == null) {
                        return null;
                    }
                } finally {
                    this.delayList.clear();
                }
            } while (!SerialControl.CC.tryAcquire(tPoll.getSerial()));
            return tPoll;
        }

        public boolean removeFromArrayList(T t2) {
            List<T> list = this.arrayList;
            if (list != null) {
                return list.remove(t2);
            }
            return false;
        }

        private void addToDelayList(T t2) {
            if (this.delayList == null) {
                this.delayList = new PriorityBlockingQueue<>(11, PreparedTaskCache.delayComparator);
            }
            this.delayList.add(t2);
        }

        private void addToWaitingList(T t2) {
            if (this.waitingList == null) {
                this.waitingList = new ArrayList();
            }
            this.waitingList.add(t2);
        }

        public List<T> getAndRemove(Selector<T> selector) {
            ArrayList arrayList = new ArrayList();
            List<T> list = this.arrayList;
            if (list != null) {
                this.arrayList = getAndRemove(list, arrayList, selector);
            }
            List<T> list2 = this.waitingList;
            if (list2 != null) {
                this.waitingList = getAndRemove(list2, arrayList, selector);
            }
            return arrayList;
        }

        private void addToArrayList(T t2) {
            if (this.arrayList == null) {
                this.arrayList = new ArrayList();
            }
            if (this.arrayList.size() == 0) {
                this.arrayList.add(t2);
            } else {
                List<T> list = this.arrayList;
                list.add(compare(list, 0, list.size() - 1, t2), t2);
            }
        }

        public void changeFromWaitingList(Checker<T> checker) {
            if (this.waitingList != null) {
                int i = 0;
                while (i < this.waitingList.size()) {
                    if (checker.check(this.waitingList.get(i)) < 0) {
                        i++;
                    } else {
                        addToArrayList(this.waitingList.remove(i));
                    }
                }
            }
        }

        public T getFromArrayListOrChange(Checker<T> checker) {
            if (this.arrayList != null) {
                int i = 0;
                while (i < this.arrayList.size()) {
                    T t2 = this.arrayList.get(i);
                    long jCheck = checker.check(t2);
                    if (jCheck < 0) {
                        addToWaitingList(this.arrayList.remove(i));
                    } else {
                        if (jCheck > 0) {
                            addToDelayList(t2);
                        } else if (SerialControl.CC.tryAcquire(t2.getSerial())) {
                            return t2;
                        }
                        i++;
                    }
                }
                return (T) getFromDelayList();
            }
            return null;
        }

        public boolean add(T t2, Checker<T> checker) {
            if (t2 == null) {
                return false;
            }
            if (checker.check(t2) < 0) {
                addToWaitingList(t2);
                return true;
            }
            addToArrayList(t2);
            return true;
        }

        private List<T> getAndRemove(List<T> list, List<T> list2, Selector<T> selector) {
            ArrayList arrayList = new ArrayList();
            for (T t2 : list) {
                if (selector.select(t2)) {
                    list2.add(t2);
                } else {
                    arrayList.add(t2);
                }
            }
            return arrayList;
        }

        private int compare(List<T> list, int i, int i2, T t2) {
            int i3 = ((i2 - i) / 2) + i;
            if (i3 > i) {
                if (PreparedTaskCache.comparator.compare(t2, list.get(i3)) < 0) {
                    return compare(list, i, i3 - 1, t2);
                }
                int i4 = i3 + 1;
                if (i4 > i2) {
                    return i2 + 1;
                }
                return compare(list, i4, i2, t2);
            }
            Comparator<CacheWrapper> comparator = PreparedTaskCache.comparator;
            if (comparator.compare(t2, list.get(i2)) < 0) {
                if (i < i2) {
                    if (comparator.compare(t2, list.get(i)) < 0) {
                        return i;
                    }
                    return i + 1;
                }
                return i2;
            }
            return i2 + 1;
        }
    }

    public synchronized void changeNoWaitingTasks(ScheduleType scheduleType) {
        PriorityList<CacheWrapper> priorityList = this.queues.get(scheduleType);
        Objects.requireNonNull(priorityList);
        priorityList.changeFromWaitingList(waitChecker);
    }

    public synchronized void enqueueTask(CacheWrapper cacheWrapper) {
        if (cacheWrapper == null) {
            return;
        }
        PriorityList<CacheWrapper> priorityList = this.queues.get(cacheWrapper.getScheduleType());
        Objects.requireNonNull(priorityList);
        priorityList.add(cacheWrapper, waitChecker);
    }

    public synchronized CacheWrapper findActiveTask(ScheduleType scheduleType) {
        PriorityList<CacheWrapper> priorityList;
        priorityList = this.queues.get(scheduleType);
        Objects.requireNonNull(priorityList);
        return priorityList.getFromArrayListOrChange(waitChecker);
    }

    public PreparedTaskCache(ScheduleContext scheduleContext) {
        this.context = scheduleContext;
        for (ScheduleType scheduleType : ScheduleType.ScheduleTypeCache.values()) {
            this.queues.put((EnumMap<ScheduleType, PriorityList<CacheWrapper>>) scheduleType, (ScheduleType) new PriorityList<>());
        }
    }

    public synchronized CacheWrapper dequeueActiveTask(ScheduleType scheduleType, CacheWrapper cacheWrapper) {
        if (cacheWrapper == null) {
            return null;
        }
        PriorityList<CacheWrapper> priorityList = this.queues.get(scheduleType);
        Objects.requireNonNull(priorityList);
        if (!priorityList.removeFromArrayList(cacheWrapper)) {
            return null;
        }
        return cacheWrapper;
    }

    public synchronized List<CacheWrapper> getAndRemoveTasks(ScheduleType scheduleType, Selector<CacheWrapper> selector) {
        PriorityList<CacheWrapper> priorityList;
        priorityList = this.queues.get(scheduleType);
        Objects.requireNonNull(priorityList);
        return priorityList.getAndRemove(selector);
    }
}
