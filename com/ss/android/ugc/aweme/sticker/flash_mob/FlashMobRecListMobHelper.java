package com.ss.android.ugc.aweme.sticker.flash_mob;

import X.C2306101F8j;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes10.dex */
public final class FlashMobRecListMobHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static EventMapBuilder LIZ(ShortVideoContext shortVideoContext) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("creation_id", shortVideoContext.F);
        eventMapBuilderNewBuilder.appendParam("shoot_way", shortVideoContext.getEditReportModel().getShootWay());
        eventMapBuilderNewBuilder.appendParam("content_type", shortVideoContext.getEditReportModel().getContentType());
        eventMapBuilderNewBuilder.appendParam("content_source", shortVideoContext.getEditReportModel().getContentSource());
        eventMapBuilderNewBuilder.appendParam("enter_from", shortVideoContext.getEditReportModel().getEnterFrom());
        return eventMapBuilderNewBuilder;
    }

    public static EventMapBuilder LIZIZ(IEditDataDelegate iEditDataDelegate) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("creation_id", iEditDataDelegate.getShortVideoContext().getEditContextModel().getCreationId());
        eventMapBuilderNewBuilder.appendParam("shoot_way", iEditDataDelegate.getShortVideoContext().getEditReportModel().getShootWay());
        eventMapBuilderNewBuilder.appendParam("content_type", iEditDataDelegate.getMobData().getContentType());
        eventMapBuilderNewBuilder.appendParam("content_source", iEditDataDelegate.getMobData().getContentSource());
        eventMapBuilderNewBuilder.appendParam("enter_from", iEditDataDelegate.getMobData().getEnterFrom());
        return eventMapBuilderNewBuilder;
    }

    public static void LIZJ(IEditDataDelegate editData, C2306101F8j recommendItem, FlashMobRecScene recScene, boolean z) {
        Intrinsics.checkNotNullParameter(recommendItem, "recommendItem");
        Intrinsics.checkNotNullParameter(recScene, "recScene");
        Intrinsics.checkNotNullParameter(editData, "editData");
        if (recommendItem.LIZIZ) {
            return;
        }
        recommendItem.LIZIZ = true;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new FlashMobRecListMobHelper$mobOnBindViewHolder$1(editData, recommendItem, recScene, z, null), 3, null);
    }

    public static void LIZLLL(C2306101F8j recommendItem, FlashMobRecScene recScene, boolean z, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(recommendItem, "recommendItem");
        Intrinsics.checkNotNullParameter(recScene, "recScene");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        if (recommendItem.LIZIZ) {
            return;
        }
        recommendItem.LIZIZ = true;
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new FlashMobRecListMobHelper$mobOnBindViewHolder$2(shortVideoContext, recommendItem, recScene, z, null), 3, null);
    }

    public static void LJFF(IEditDataDelegate editData, C2306101F8j recommendItem, FlashMobRecScene recScene, boolean z) {
        Intrinsics.checkNotNullParameter(recommendItem, "recommendItem");
        Intrinsics.checkNotNullParameter(recScene, "recScene");
        Intrinsics.checkNotNullParameter(editData, "editData");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new FlashMobRecListMobHelper$mobOnRecItemClicked$1(editData, recommendItem, recScene, z, null), 3, null);
    }

    public static void LJI(C2306101F8j recommendItem, FlashMobRecScene recScene, boolean z, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(recommendItem, "recommendItem");
        Intrinsics.checkNotNullParameter(recScene, "recScene");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new FlashMobRecListMobHelper$mobOnRecItemClicked$2(shortVideoContext, recommendItem, recScene, z, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(java.lang.String r14, java.lang.String r15, boolean r16, int r17, com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate r18, boolean r19) {
        /*
            r8 = 0
            java.lang.String r0 = "flashMobTitleFrom"
            r9 = r15
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "editData"
            r3 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            X.0SqE r0 = r3.getShortVideoContext()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r0.getEditReportModel()
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r2 = r0.getFlashMobStruct()
            X.0SqE r0 = r3.getShortVideoContext()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r0.getEditReportModel()
            com.ss.ugc.aweme.creative.FlashMobExtraData r1 = r0.getFlashMobExtraData()
            r6 = 0
            if (r1 == 0) goto L3f
            if (r2 == 0) goto L98
            com.ss.ugc.aweme.FlashMobInfoStruct r0 = r2.flashMobInfo
            if (r0 == 0) goto L98
            java.lang.String r0 = r0.id
        L31:
            r1.setFlashMobId(r0)
            if (r2 == 0) goto L96
            com.ss.ugc.aweme.FlashMobInfoStruct r0 = r2.flashMobInfo
            if (r0 == 0) goto L96
            java.lang.String r0 = r0.text
        L3c:
            r1.setFlashMobTitle(r0)
        L3f:
            X.0SqE r0 = r3.getShortVideoContext()
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r0.getEditReportModel()
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r0 = r0.getFlashMobStruct()
            if (r0 == 0) goto L53
            com.ss.ugc.aweme.FlashMobInfoStruct r0 = r0.flashMobInfo
            if (r0 == 0) goto L53
            java.lang.String r6 = r0.id
        L53:
            if (r2 == 0) goto L60
            java.util.HashMap r1 = r2.getParams()
            if (r1 == 0) goto L60
            java.lang.String r0 = "flash_mob_title_from"
            r1.put(r0, r9)
        L60:
            X.0SpP r0 = r3.LJZ()
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r0 = r0.LJ()
            if (r0 == 0) goto L94
            com.ss.ugc.aweme.FlashMobInfoStruct r0 = r0.flashMobInfo
            if (r0 == 0) goto L94
            boolean r0 = r0.isJoinMode
            r4 = 1
            if (r0 != r4) goto L94
        L73:
            kotlinx.coroutines.CoroutineDispatcher r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            kotlinx.coroutines.CoroutineScope r13 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r0)
            r12 = 0
            com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobRecListMobHelper$mobOnGatherResult$2 r2 = new com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobRecListMobHelper$mobOnGatherResult$2
            r11 = r19
            r5 = r17
            r10 = r16
            r7 = r14
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r17 = 3
            r14 = r12
            r15 = r12
            r16 = r2
            r18 = r12
            kotlinx.coroutines.BuildersKt.launch$default(r13, r14, r15, r16, r17, r18)
            return
        L94:
            r4 = 0
            goto L73
        L96:
            r0 = r6
            goto L3c
        L98:
            r0 = r6
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobRecListMobHelper.LJ(java.lang.String, java.lang.String, boolean, int, com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate, boolean):void");
    }
}
