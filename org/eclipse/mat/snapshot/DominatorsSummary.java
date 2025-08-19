package org.eclipse.mat.snapshot;

import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import org.eclipse.mat.collect.SetInt;
import org.eclipse.mat.snapshot.model.IObject;

/* loaded from: classes49.dex */
public final class DominatorsSummary {
    public ClassDominatorRecord[] classDominatorRecords;
    public ClassloaderDominatorRecord[] classloaderDominatorRecords;
    public Object data;
    public ISnapshot snapshot;
    public static final Comparator<Object> COMPARE_BY_NAME = new Comparator<Object>() { // from class: org.eclipse.mat.snapshot.DominatorsSummary.1
        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            if (obj instanceof ClassDominatorRecord) {
                return ((ClassDominatorRecord) obj).getClassName().compareTo(((ClassDominatorRecord) obj2).getClassName());
            }
            return ((ClassloaderDominatorRecord) obj).getName().compareTo(((ClassloaderDominatorRecord) obj2).getName());
        }
    };
    public static final Comparator<Object> COMPARE_BY_DOMINATORS = new Comparator<Object>() { // from class: org.eclipse.mat.snapshot.DominatorsSummary.2
        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            int dominatorCount;
            int dominatorCount2;
            if (obj instanceof ClassDominatorRecord) {
                dominatorCount = ((ClassDominatorRecord) obj).getDominatorCount();
                dominatorCount2 = ((ClassDominatorRecord) obj2).getDominatorCount();
            } else {
                dominatorCount = ((ClassloaderDominatorRecord) obj).getDominatorCount();
                dominatorCount2 = ((ClassloaderDominatorRecord) obj2).getDominatorCount();
            }
            if (dominatorCount > dominatorCount2) {
                return 1;
            }
            if (dominatorCount == dominatorCount2) {
                return 0;
            }
            return -1;
        }
    };
    public static final Comparator<Object> COMPARE_BY_DOMINATED = new Comparator<Object>() { // from class: org.eclipse.mat.snapshot.DominatorsSummary.3
        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            int dominatedCount;
            int dominatedCount2;
            if (obj instanceof ClassDominatorRecord) {
                dominatedCount = ((ClassDominatorRecord) obj).getDominatedCount();
                dominatedCount2 = ((ClassDominatorRecord) obj2).getDominatedCount();
            } else {
                dominatedCount = ((ClassloaderDominatorRecord) obj).getDominatedCount();
                dominatedCount2 = ((ClassloaderDominatorRecord) obj2).getDominatedCount();
            }
            if (dominatedCount > dominatedCount2) {
                return 1;
            }
            if (dominatedCount == dominatedCount2) {
                return 0;
            }
            return -1;
        }
    };
    public static final Comparator<Object> COMPARE_BY_DOMINATED_HEAP_SIZE = new Comparator<Object>() { // from class: org.eclipse.mat.snapshot.DominatorsSummary.4
        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            long dominatedNetSize;
            long dominatedNetSize2;
            if (obj instanceof ClassDominatorRecord) {
                dominatedNetSize = ((ClassDominatorRecord) obj).getDominatedNetSize();
                dominatedNetSize2 = ((ClassDominatorRecord) obj2).getDominatedNetSize();
            } else {
                dominatedNetSize = ((ClassloaderDominatorRecord) obj).getDominatedNetSize();
                dominatedNetSize2 = ((ClassloaderDominatorRecord) obj2).getDominatedNetSize();
            }
            if (dominatedNetSize > dominatedNetSize2) {
                return 1;
            }
            if (dominatedNetSize == dominatedNetSize2) {
                return 0;
            }
            return -1;
        }
    };
    public static final Comparator<Object> COMPARE_BY_DOMINATOR_HEAP_SIZE = new Comparator<Object>() { // from class: org.eclipse.mat.snapshot.DominatorsSummary.5
        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            long dominatorNetSize;
            long dominatorNetSize2;
            if (obj instanceof ClassDominatorRecord) {
                dominatorNetSize = ((ClassDominatorRecord) obj).getDominatorNetSize();
                dominatorNetSize2 = ((ClassDominatorRecord) obj2).getDominatorNetSize();
            } else {
                dominatorNetSize = ((ClassloaderDominatorRecord) obj).getDominatorNetSize();
                dominatorNetSize2 = ((ClassloaderDominatorRecord) obj2).getDominatorNetSize();
            }
            if (dominatorNetSize > dominatorNetSize2) {
                return 1;
            }
            if (dominatorNetSize == dominatorNetSize2) {
                return 0;
            }
            return -1;
        }
    };
    public static final Comparator<Object> COMPARE_BY_DOMINATED_RETAINED_HEAP_SIZE = new Comparator<Object>() { // from class: org.eclipse.mat.snapshot.DominatorsSummary.6
        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            long dominatedRetainedSize;
            long dominatedRetainedSize2;
            if (obj instanceof ClassDominatorRecord) {
                dominatedRetainedSize = ((ClassDominatorRecord) obj).getDominatedRetainedSize();
                dominatedRetainedSize2 = ((ClassDominatorRecord) obj2).getDominatedRetainedSize();
            } else {
                dominatedRetainedSize = ((ClassloaderDominatorRecord) obj).getDominatedRetainedSize();
                dominatedRetainedSize2 = ((ClassloaderDominatorRecord) obj2).getDominatedRetainedSize();
            }
            if (dominatedRetainedSize > dominatedRetainedSize2) {
                return 1;
            }
            if (dominatedRetainedSize == dominatedRetainedSize2) {
                return 0;
            }
            return -1;
        }
    };
    public static final Comparator<Object> COMPARE_BY_DOMINATOR_RETAINED_HEAP_SIZE = new Comparator<Object>() { // from class: org.eclipse.mat.snapshot.DominatorsSummary.7
        @Override // java.util.Comparator
        public int compare(Object obj, Object obj2) {
            long dominatorRetainedSize;
            long dominatorRetainedSize2;
            if (obj instanceof ClassDominatorRecord) {
                dominatorRetainedSize = ((ClassDominatorRecord) obj).getDominatorRetainedSize();
                dominatorRetainedSize2 = ((ClassDominatorRecord) obj2).getDominatorRetainedSize();
            } else {
                dominatorRetainedSize = ((ClassloaderDominatorRecord) obj).getDominatorRetainedSize();
                dominatorRetainedSize2 = ((ClassloaderDominatorRecord) obj2).getDominatorRetainedSize();
            }
            if (dominatorRetainedSize > dominatorRetainedSize2) {
                return 1;
            }
            if (dominatorRetainedSize == dominatorRetainedSize2) {
                return 0;
            }
            return -1;
        }
    };

    public static class ClassDominatorRecord {
        public int classId;
        public String className;
        public int classloaderId;
        public long dominatedNetSize;
        public long dominatedRetainedSize;
        public long dominatorNetSize;
        public long dominatorRetainedSize;
        public DominatorsSummary summary;
        public SetInt dominated = new SetInt(LivePhotoEditExperiments.DEFAULT);
        public SetInt dominator = new SetInt(LivePhotoEditExperiments.DEFAULT);

        public int getClassId() {
            return this.classId;
        }

        public String getClassName() {
            return this.className;
        }

        public int getClassloaderId() {
            return this.classloaderId;
        }

        public long getDominatedNetSize() {
            return this.dominatedNetSize;
        }

        public long getDominatedRetainedSize() {
            return this.dominatedRetainedSize;
        }

        public long getDominatorNetSize() {
            return this.dominatorNetSize;
        }

        public long getDominatorRetainedSize() {
            return this.dominatorRetainedSize;
        }

        public DominatorsSummary getSummary() {
            return this.summary;
        }

        public int[] getDominated() {
            return this.dominated.toArray();
        }

        public int getDominatedCount() {
            return this.dominated.size();
        }

        public int getDominatorCount() {
            return this.dominator.size();
        }

        public int[] getDominators() {
            return this.dominator.toArray();
        }

        public void setClassId(int i) {
            this.classId = i;
        }

        public void setClassName(String str) {
            this.className = str;
        }

        public void setClassloaderId(int i) {
            this.classloaderId = i;
        }

        public void setDominatedRetainedSize(long j) {
            this.dominatedRetainedSize = j;
        }

        public void setDominatorRetainedSize(long j) {
            this.dominatorRetainedSize = j;
        }

        public boolean addDominated(int i) {
            return this.dominated.add(i);
        }

        public void addDominatedNetSize(long j) {
            this.dominatedNetSize += j;
        }

        public boolean addDominator(int i) {
            return this.dominator.add(i);
        }

        public void addDominatorNetSize(long j) {
            this.dominatorNetSize += j;
        }
    }

    public static class ClassloaderDominatorRecord {
        public int dominated;
        public long dominatedNetSize;
        public long dominatedRetainedSize;
        public int dominator;
        public long dominatorNetSize;
        public long dominatorRetainedSize;
        public int id;
        public String name;
        public List<ClassDominatorRecord> records = new ArrayList();

        public int getDominatedCount() {
            return this.dominated;
        }

        public long getDominatedNetSize() {
            return this.dominatedNetSize;
        }

        public long getDominatedRetainedSize() {
            return this.dominatedRetainedSize;
        }

        public int getDominatorCount() {
            return this.dominator;
        }

        public long getDominatorNetSize() {
            return this.dominatorNetSize;
        }

        public long getDominatorRetainedSize() {
            return this.dominatorRetainedSize;
        }

        public int getId() {
            return this.id;
        }

        public String getName() {
            return this.name;
        }

        public List<ClassDominatorRecord> getRecords() {
            return this.records;
        }

        public void setDominatedRetainedSize(long j) {
            this.dominatedRetainedSize = j;
        }

        public void setDominatorRetainedSize(long j) {
            this.dominatorRetainedSize = j;
        }

        public void setId(int i) {
            this.id = i;
        }
    }

    public ClassDominatorRecord[] getClassDominatorRecords() {
        return this.classDominatorRecords;
    }

    public Object getData() {
        return this.data;
    }

    public ClassloaderDominatorRecord[] getClassloaderDominatorRecords() {
        return getClassloaderDominatorRecords(ClassloaderDominatorRecord.class);
    }

    public void setData(Object obj) {
        this.data = obj;
    }

    public static Comparator<Object> reverseComparator(final Comparator<Object> comparator) {
        return new Comparator<Object>() { // from class: org.eclipse.mat.snapshot.DominatorsSummary.8
            @Override // java.util.Comparator
            public int compare(Object obj, Object obj2) {
                return comparator.compare(obj2, obj);
            }
        };
    }

    public <C extends ClassloaderDominatorRecord> C[] getClassloaderDominatorRecords(Class<C> cls) {
        synchronized (this) {
            if (this.classloaderDominatorRecords == null) {
                this.classloaderDominatorRecords = load(cls);
            }
        }
        return (C[]) this.classloaderDominatorRecords;
    }

    private ClassloaderDominatorRecord[] load(Class<ClassloaderDominatorRecord> cls) throws IllegalAccessException, InstantiationException {
        try {
            HashMap map = new HashMap();
            for (ClassDominatorRecord classDominatorRecord : this.classDominatorRecords) {
                ClassloaderDominatorRecord classloaderDominatorRecordNewInstance = (ClassloaderDominatorRecord) map.get(Integer.valueOf(classDominatorRecord.getClassloaderId()));
                if (classloaderDominatorRecordNewInstance == null) {
                    Integer numValueOf = Integer.valueOf(classDominatorRecord.getClassloaderId());
                    classloaderDominatorRecordNewInstance = cls.newInstance();
                    map.put(numValueOf, classloaderDominatorRecordNewInstance);
                    classloaderDominatorRecordNewInstance.setId(classDominatorRecord.getClassloaderId());
                    if (classloaderDominatorRecordNewInstance.getId() == -1) {
                        classloaderDominatorRecordNewInstance.name = "<ROOT>";
                    } else {
                        IObject object = this.snapshot.getObject(classloaderDominatorRecordNewInstance.id);
                        String classSpecificName = object.getClassSpecificName();
                        classloaderDominatorRecordNewInstance.name = classSpecificName;
                        if (classSpecificName == null) {
                            classloaderDominatorRecordNewInstance.name = object.getTechnicalName();
                        }
                    }
                }
                classloaderDominatorRecordNewInstance.dominated += classDominatorRecord.getDominatedCount();
                classloaderDominatorRecordNewInstance.dominator += classDominatorRecord.getDominatorCount();
                classloaderDominatorRecordNewInstance.dominatedNetSize += classDominatorRecord.getDominatedNetSize();
                classloaderDominatorRecordNewInstance.dominatorNetSize += classDominatorRecord.getDominatorNetSize();
                classloaderDominatorRecordNewInstance.records.add(classDominatorRecord);
            }
            return (ClassloaderDominatorRecord[]) map.values().toArray(new ClassloaderDominatorRecord[map.size()]);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public DominatorsSummary(ClassDominatorRecord[] classDominatorRecordArr, ISnapshot iSnapshot) {
        this.classDominatorRecords = classDominatorRecordArr;
        this.snapshot = iSnapshot;
        for (ClassDominatorRecord classDominatorRecord : classDominatorRecordArr) {
            classDominatorRecord.summary = this;
        }
    }
}
