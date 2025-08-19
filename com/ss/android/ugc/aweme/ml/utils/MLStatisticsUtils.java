package com.ss.android.ugc.aweme.ml.utils;

import X.C13C9;
import X.C199926134f;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class MLStatisticsUtils {
    public static boolean LIZ;
    public static ArrayList<OneDayInfo> LIZIZ;
    public static long LIZJ;
    public static long LIZLLL;
    public static long LJ;

    public static final class OneDayInfo {

        @SerializedName("count")
        public int count;

        @SerializedName("monthday")
        public int monthday;

        @SerializedName("oneDaylist")
        public ArrayList<OneOpenInfo> oneDayList;

        @SerializedName("systemTime")
        public long systemTime;

        @SerializedName("weekday")
        public int weekday;

        public final int getCount() {
            return this.count;
        }

        public final int getMonthday() {
            return this.monthday;
        }

        public final ArrayList<OneOpenInfo> getOneDayList() {
            return this.oneDayList;
        }

        public final long getSystemTime() {
            return this.systemTime;
        }

        public final int getWeekday() {
            return this.weekday;
        }

        public final void setCount(int i) {
            this.count = i;
        }

        public final void setMonthday(int i) {
            this.monthday = i;
        }

        public final void setOneDayList(ArrayList<OneOpenInfo> arrayList) {
            this.oneDayList = arrayList;
        }

        public final void setSystemTime(long j) {
            this.systemTime = j;
        }

        public final void setWeekday(int i) {
            this.weekday = i;
        }
    }

    public static final class OneOpenInfo {

        @SerializedName("beginTime")
        public long beginTime = -1;

        @SerializedName("endTime")
        public long endTime = -1;

        public final long getBeginTime() {
            return this.beginTime;
        }

        public final long getEndTime() {
            return this.endTime;
        }

        public final void setBeginTime(long j) {
            this.beginTime = j;
        }

        public final void setEndTime(long j) {
            this.endTime = j;
        }
    }

    public static final class SaveContent {

        @SerializedName("daysList")
        public ArrayList<OneDayInfo> daysList;

        public final ArrayList<OneDayInfo> getDaysList() {
            return this.daysList;
        }

        public final void setDaysList(ArrayList<OneDayInfo> arrayList) {
            this.daysList = arrayList;
        }
    }

    public static void LJFF() {
        Integer numValueOf;
        C199926134f.LJIIL("lastEndTime", LIZLLL);
        if (LIZIZ == null) {
            return;
        }
        SaveContent saveContent = new SaveContent();
        ArrayList<OneDayInfo> arrayList = new ArrayList<>();
        ArrayList<OneDayInfo> arrayList2 = LIZIZ;
        if (arrayList2 == null) {
            return;
        }
        Iterator<OneDayInfo> it = arrayList2.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            OneDayInfo next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            arrayList.add(next);
        }
        saveContent.setDaysList(arrayList);
        String strLIZIZ = C13C9.LIZIZ(saveContent);
        C199926134f.LJIILIIL("ml#feature_statistics", strLIZIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("storeDaysList size=");
        ArrayList<OneDayInfo> arrayList3 = LIZIZ;
        if (arrayList3 != null) {
            numValueOf = Integer.valueOf(arrayList3.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" content=");
        sb.append(strLIZIZ);
        StringBuilderCache.release(sb);
    }

    public static float LIZIZ(int i) {
        ArrayList<OneDayInfo> arrayList = LIZIZ;
        if (arrayList == null) {
            return 0.0f;
        }
        int size = arrayList.size() - 1;
        int i2 = 0;
        int count = 0;
        while (i2 < i) {
            if (size >= 0) {
                count += arrayList.get(size).getCount();
            }
            i2++;
            size--;
        }
        return (count - 1) / i;
    }

    public static Long LJ(int i) {
        ArrayList<OneOpenInfo> oneDayList;
        long endTime;
        ArrayList<OneDayInfo> arrayList = LIZIZ;
        if (arrayList == null) {
            return 0L;
        }
        int size = arrayList.size() - 1;
        long j = 0;
        int i2 = 0;
        while (i2 < i) {
            if (size >= 0 && (oneDayList = arrayList.get(size).getOneDayList()) != null) {
                int size2 = oneDayList.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    if (size != arrayList.size() - 1 || i3 != oneDayList.size() - 1) {
                        if (oneDayList.get(i3).getEndTime() <= oneDayList.get(i3).getBeginTime()) {
                            endTime = 0;
                        } else {
                            endTime = oneDayList.get(i3).getEndTime() - oneDayList.get(i3).getBeginTime();
                        }
                        j += endTime;
                    }
                }
            }
            i2++;
            size--;
        }
        return Long.valueOf(j);
    }

    public static Long LIZ(int i) {
        long endTime;
        ArrayList<OneDayInfo> arrayList = LIZIZ;
        if (arrayList == null) {
            return 0L;
        }
        int size = arrayList.size() - 1;
        long j = 0;
        int i2 = 0;
        int count = 0;
        while (i2 < i) {
            if (size >= 0) {
                count += arrayList.get(size).getCount();
                ArrayList<OneOpenInfo> oneDayList = arrayList.get(size).getOneDayList();
                if (oneDayList != null) {
                    int size2 = oneDayList.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        if (size != arrayList.size() - 1 || i3 != oneDayList.size() - 1) {
                            if (oneDayList.get(i3).getEndTime() <= oneDayList.get(i3).getBeginTime()) {
                                endTime = 0;
                            } else {
                                endTime = oneDayList.get(i3).getEndTime() - oneDayList.get(i3).getBeginTime();
                            }
                            j += endTime;
                        }
                    }
                }
            }
            i2++;
            size--;
        }
        int i4 = count - 1;
        if (i4 <= 0) {
            return 0L;
        }
        return Long.valueOf(j / i4);
    }

    public static Long LIZJ(int i) {
        ArrayList<OneOpenInfo> oneDayList;
        ArrayList<OneDayInfo> arrayList = LIZIZ;
        if (arrayList == null) {
            return 0L;
        }
        int size = arrayList.size() - 1;
        long endTime = 0;
        int i2 = 0;
        while (i2 < i) {
            if (size >= 0 && (oneDayList = arrayList.get(size).getOneDayList()) != null) {
                int size2 = oneDayList.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    if ((size != arrayList.size() - 1 || i3 != oneDayList.size() - 1) && oneDayList.get(i3).getEndTime() > 0 && oneDayList.get(i3).getBeginTime() > 0 && oneDayList.get(i3).getEndTime() > oneDayList.get(i3).getBeginTime() && oneDayList.get(i3).getEndTime() - oneDayList.get(i3).getBeginTime() > endTime) {
                        endTime = oneDayList.get(i3).getEndTime() - oneDayList.get(i3).getBeginTime();
                    }
                }
            }
            i2++;
            size--;
        }
        return Long.valueOf(endTime);
    }

    public static Long LIZLLL(int i) {
        ArrayList<OneOpenInfo> oneDayList;
        ArrayList<OneDayInfo> arrayList = LIZIZ;
        long j = 0;
        if (arrayList == null) {
            return 0L;
        }
        int size = arrayList.size() - 1;
        long endTime = 100000000;
        int i2 = 0;
        while (i2 < i) {
            if (size >= 0 && (oneDayList = arrayList.get(size).getOneDayList()) != null) {
                int size2 = oneDayList.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    if ((size != arrayList.size() - 1 || i3 != oneDayList.size() - 1) && oneDayList.get(i3).getEndTime() > 0 && oneDayList.get(i3).getBeginTime() > 0 && oneDayList.get(i3).getEndTime() > oneDayList.get(i3).getBeginTime() && oneDayList.get(i3).getEndTime() - oneDayList.get(i3).getBeginTime() < endTime) {
                        endTime = oneDayList.get(i3).getEndTime() - oneDayList.get(i3).getBeginTime();
                    }
                }
            }
            i2++;
            size--;
        }
        if (endTime != 100000000) {
            j = endTime;
        }
        return Long.valueOf(j);
    }
}
