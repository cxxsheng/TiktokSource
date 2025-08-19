package com.ss.android.ugc.gamora.editor.sticker.panel.utils;

import X.InterfaceC1379550ltW;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.flash_mob.FlashMobMobHelper;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import kotlin.jvm.internal.ALambdaS16S2200000_9;
import kotlin.jvm.internal.ALambdaS33S2100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes24.dex */
public final class EditStickerPanelMobHelperKt {
    public static final void LIZJ(InterfaceC1379550ltW datas) {
        Intrinsics.checkNotNullParameter(datas, "datas");
        CreativeMonitorExperiment.LJII("enter_infosticker_search", new ALambdaS16S2200000_9(datas, datas.getShortVideoContext(), "sticker", "", 10));
    }

    public static final void LJIIL(InterfaceC1379550ltW dataProvider, String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(dataProvider, "dataProvider");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new EditStickerPanelMobHelperKt$mobStickerViewShow$$inlined$mobOpti$1(null, dataProvider, enterMethod), 2, null);
    }

    public static final void LIZIZ(VideoPublishEditModel publishEditModel, String currentCategoryName, String currentTabId) {
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        Intrinsics.checkNotNullParameter(currentCategoryName, "currentCategoryName");
        Intrinsics.checkNotNullParameter(currentTabId, "currentTabId");
        CreativeMonitorExperiment.LJII("enter_infosticker_search", new ALambdaS33S2100000_9(publishEditModel, currentCategoryName, currentTabId, 26));
    }

    public static final void LIZLLL(VideoPublishEditModel publishEditModel, String str, String logPb) {
        Intrinsics.checkNotNullParameter(logPb, "logPb");
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        CreativeMonitorExperiment.LJII("infosticker_search_sug", new ALambdaS33S2100000_9(publishEditModel, str, logPb, 27));
    }

    public static final void LJI(int i, String str, String str2) {
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new EditStickerPanelMobHelperKt$mobPanelSlide$$inlined$mobOpti$1(null, str, str2, i), 2, null);
    }

    public static final void LIZ(String type, InteractStickerStruct interactStickerStruct, EventMapBuilder eventMapBuilder) {
        FlashMobInfoStruct flashMobInfoStruct;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        if (Intrinsics.areEqual(type, "flash_mob")) {
            int i = 1;
            eventMapBuilder.appendParam("is_initiator", !FlashMobMobHelper.LIZ(interactStickerStruct) ? 1 : 0);
            String str = null;
            if (interactStickerStruct == null || interactStickerStruct.flashMobInfo == null) {
                i = 0;
            }
            eventMapBuilder.appendParam("has_flash_mob", i);
            if (interactStickerStruct != null && (flashMobInfoStruct = interactStickerStruct.flashMobInfo) != null) {
                str = flashMobInfoStruct.id;
            }
            eventMapBuilder.appendParam("flash_mob_id", str);
        }
    }

    public static final void LJ(InterfaceC1379550ltW datas, String tabName, int i, boolean z) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(datas, "datas");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new EditStickerPanelMobHelperKt$mobPanelClick$$inlined$mobOpti$1(null, datas, tabName, i, z), 2, null);
    }

    public static final void LJFF(int i, String str, String tabName, String closeMethod) {
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(closeMethod, "closeMethod");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new EditStickerPanelMobHelperKt$mobPanelClose$$inlined$mobOpti$1(null, str, tabName, i, closeMethod), 2, null);
    }

    public static final void LJIIIZ(String str, String type, InterfaceC1379550ltW datas, boolean z) {
        Intrinsics.checkNotNullParameter(datas, "datas");
        Intrinsics.checkNotNullParameter(type, "type");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new EditStickerPanelMobHelperKt$mobStickerExtend$$inlined$mobOpti$1(null, str, type, datas, z), 2, null);
    }

    public static final void LJII(InterfaceC1379550ltW datas, String str, String type, String selectFrom, String str2, boolean z, int i, String str3, String str4, boolean z2) {
        Intrinsics.checkNotNullParameter(datas, "datas");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(selectFrom, "selectFrom");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new EditStickerPanelMobHelperKt$mobStickerClick$$inlined$mobOpti$1(null, datas, str, type, selectFrom, str2, z, i, str4, str3, z2), 2, null);
    }

    public static final void LJIIJ(InterfaceC1379550ltW datas, String str, String type, String selectFrom, String str2, boolean z, int i, String str3, String str4, Boolean bool) {
        Intrinsics.checkNotNullParameter(datas, "datas");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(selectFrom, "selectFrom");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new EditStickerPanelMobHelperKt$mobStickerShow$$inlined$mobOpti$1(null, datas, str, type, selectFrom, str2, z, i, str4, str3, bool), 2, null);
    }
}
