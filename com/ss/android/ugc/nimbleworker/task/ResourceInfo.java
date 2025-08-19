package com.ss.android.ugc.nimbleworker.task;

/* loaded from: classes21.dex */
public interface ResourceInfo {

    /* renamed from: com.ss.android.ugc.nimbleworker.task.ResourceInfo$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static double $default$_$Resource$CpuPercent(ResourceInfo resourceInfo) {
            return -1.0d;
        }

        public static double $default$_$Resource$LocalIOPercent(ResourceInfo resourceInfo) {
            return -1.0d;
        }

        public static double $default$_$Resource$RemoteIOPercent(ResourceInfo resourceInfo) {
            return -1.0d;
        }
    }

    double _$Resource$CpuPercent();

    double _$Resource$LocalIOPercent();

    double _$Resource$RemoteIOPercent();
}
