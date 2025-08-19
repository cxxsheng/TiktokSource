package com.ss.android.ugc.aweme.publish;

import X.C556001zP;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("infini_single_video_edit_page_pre_publish_black_list_experiments")
/* loaded from: classes.dex */
public final class InfiniSingleVideoEditPagePrePublishBlackListExperiments {

    @Group(isDefault = true, value = "延时")
    public static final OriginBlackList LIZ = new OriginBlackList("", "");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, new Function0<C556001zP>() { // from class: com.ss.android.ugc.aweme.publish.InfiniSingleVideoEditPagePrePublishBlackListExperiments$blackList$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0042 A[Catch: all -> 0x009c, TryCatch #0 {all -> 0x009c, blocks: (B:7:0x002d, B:10:0x0038, B:15:0x0047, B:17:0x0051, B:19:0x005d, B:21:0x0063, B:23:0x006b, B:26:0x0072, B:28:0x007c, B:30:0x0089, B:34:0x0094, B:33:0x0090, B:14:0x0042), top: B:39:0x002d }] */
        /* JADX WARN: Removed duplicated region for block: B:23:0x006b A[Catch: all -> 0x009c, TryCatch #0 {all -> 0x009c, blocks: (B:7:0x002d, B:10:0x0038, B:15:0x0047, B:17:0x0051, B:19:0x005d, B:21:0x0063, B:23:0x006b, B:26:0x0072, B:28:0x007c, B:30:0x0089, B:34:0x0094, B:33:0x0090, B:14:0x0042), top: B:39:0x002d }] */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0090 A[Catch: all -> 0x009c, TryCatch #0 {all -> 0x009c, blocks: (B:7:0x002d, B:10:0x0038, B:15:0x0047, B:17:0x0051, B:19:0x005d, B:21:0x0063, B:23:0x006b, B:26:0x0072, B:28:0x007c, B:30:0x0089, B:34:0x0094, B:33:0x0090, B:14:0x0042), top: B:39:0x002d }] */
        /* JADX WARN: Type inference failed for: r0v3, types: [T, java.util.Set] */
        /* JADX WARN: Type inference failed for: r0v4, types: [T, java.util.Set] */
        @Override // kotlin.jvm.functions.Function0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public /* bridge */ /* synthetic */ X.C556001zP invoke() {
            /*
                r12 = this;
                com.bytedance.ies.abmock.SettingsManager r2 = com.bytedance.ies.abmock.SettingsManager.getInstance()
                java.lang.Class<com.ss.android.ugc.aweme.publish.InfiniSingleVideoEditPagePrePublishBlackListExperiments$OriginBlackList> r1 = com.ss.android.ugc.aweme.publish.InfiniSingleVideoEditPagePrePublishBlackListExperiments.OriginBlackList.class
                com.ss.android.ugc.aweme.publish.InfiniSingleVideoEditPagePrePublishBlackListExperiments$OriginBlackList r5 = com.ss.android.ugc.aweme.publish.InfiniSingleVideoEditPagePrePublishBlackListExperiments.LIZ
                java.lang.String r0 = "infini_single_video_edit_page_pre_publish_black_list_experiments"
                java.lang.Object r0 = r2.getValueSafely(r0, r1, r5)
                com.ss.android.ugc.aweme.publish.InfiniSingleVideoEditPagePrePublishBlackListExperiments$OriginBlackList r0 = (com.ss.android.ugc.aweme.publish.InfiniSingleVideoEditPagePrePublishBlackListExperiments.OriginBlackList) r0
                if (r0 != 0) goto L2b
                com.ss.android.ugc.aweme.publish.InfiniSingleVideoEditPagePrePublishBlackListExperiments$OriginBlackList r0 = com.ss.android.ugc.aweme.publish.InfiniSingleVideoEditPagePrePublishBlackListExperiments.LIZ
            L14:
                kotlin.jvm.internal.Ref$ObjectRef r4 = new kotlin.jvm.internal.Ref$ObjectRef
                r4.<init>()
                java.util.Set r0 = kotlin.collections.SetsKt__SetsKt.emptySet()
                r4.element = r0
                kotlin.jvm.internal.Ref$ObjectRef r3 = new kotlin.jvm.internal.Ref$ObjectRef
                r3.<init>()
                java.util.Set r0 = kotlin.collections.SetsKt__SetsKt.emptySet()
                r3.element = r0
                goto L2d
            L2b:
                r5 = r0
                goto L14
            L2d:
                java.lang.String r6 = r5.getEnterFromList()     // Catch: java.lang.Throwable -> L9c
                java.lang.String r2 = ","
                r11 = 0
                r1 = 1
                r8 = 0
                if (r6 == 0) goto L42
                boolean r0 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Throwable -> L9c
                if (r0 != 0) goto L40
                r0 = 1
                goto L47
            L40:
                r0 = 0
                goto L47
            L42:
                java.util.Set r0 = kotlin.collections.SetsKt__SetsKt.emptySet()     // Catch: java.lang.Throwable -> L9c
                goto L63
            L47:
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L9c
                boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L9c
                if (r0 == 0) goto L42
                java.lang.String[] r7 = new java.lang.String[]{r2}     // Catch: java.lang.Throwable -> L9c
                r10 = 6
                r9 = r8
                java.util.List r0 = kotlin.text.StringsKt.split$default(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L9c
                if (r0 == 0) goto L42
                java.util.HashSet r0 = kotlin.collections.CollectionsKt.toHashSet(r0)     // Catch: java.lang.Throwable -> L9c
                if (r0 == 0) goto L42
            L63:
                r4.element = r0     // Catch: java.lang.Throwable -> L9c
                java.lang.String r6 = r5.getShootWayList()     // Catch: java.lang.Throwable -> L9c
                if (r6 == 0) goto L90
                boolean r0 = android.text.TextUtils.isEmpty(r6)     // Catch: java.lang.Throwable -> L9c
                if (r0 == 0) goto L72
                r1 = 0
            L72:
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)     // Catch: java.lang.Throwable -> L9c
                boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L9c
                if (r0 == 0) goto L90
                java.lang.String[] r7 = new java.lang.String[]{r2}     // Catch: java.lang.Throwable -> L9c
                r8 = 0
                r10 = 6
                r9 = r8
                java.util.List r0 = kotlin.text.StringsKt.split$default(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L9c
                if (r0 == 0) goto L90
                java.util.HashSet r0 = kotlin.collections.CollectionsKt.toHashSet(r0)     // Catch: java.lang.Throwable -> L9c
                if (r0 == 0) goto L90
                goto L94
            L90:
                java.util.Set r0 = kotlin.collections.SetsKt__SetsKt.emptySet()     // Catch: java.lang.Throwable -> L9c
            L94:
                r3.element = r0     // Catch: java.lang.Throwable -> L9c
                kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L9c
                kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L9c
                goto Laf
            L9c:
                r6 = move-exception
                java.lang.String r5 = "java/lang/Throwable"
                java.lang.String r2 = "1"
                java.lang.String r1 = "c.s.a.u.aw.pu.InfiniSingleVideoEditPagePrePublishBlackListExperiments$blackList$2"
                java.lang.String r0 = "inv1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r1, r0, r5, r2)
                java.lang.Object r0 = kotlin.ResultKt.createFailure(r6)
                kotlin.Result.m1866constructorimpl(r0)
            Laf:
                X.01zP r2 = new X.01zP
                T r1 = r4.element
                java.util.Set r1 = (java.util.Set) r1
                T r0 = r3.element
                java.util.Set r0 = (java.util.Set) r0
                r2.<init>(r1, r0)
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.publish.InfiniSingleVideoEditPagePrePublishBlackListExperiments$blackList$2.invoke():java.lang.Object");
        }
    });

    public static final class OriginBlackList {

        @SerializedName("enter_from_list")
        public final String enterFromList;

        @SerializedName("shoot_way_list")
        public final String shootWayList;

        public final OriginBlackList copy(String str, String str2) {
            return new OriginBlackList(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof OriginBlackList)) {
                return false;
            }
            OriginBlackList originBlackList = (OriginBlackList) obj;
            return Intrinsics.areEqual(this.enterFromList, originBlackList.enterFromList) && Intrinsics.areEqual(this.shootWayList, originBlackList.shootWayList);
        }

        public int hashCode() {
            String str = this.enterFromList;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.shootWayList;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("OriginBlackList(enterFromList=");
            sb.append(this.enterFromList);
            sb.append(", shootWayList=");
            sb.append(this.shootWayList);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getEnterFromList() {
            return this.enterFromList;
        }

        public final String getShootWayList() {
            return this.shootWayList;
        }

        public OriginBlackList(String str, String str2) {
            this.enterFromList = str;
            this.shootWayList = str2;
        }
    }
}
