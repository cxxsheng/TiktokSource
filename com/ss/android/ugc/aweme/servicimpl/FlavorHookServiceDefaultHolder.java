package com.ss.android.ugc.aweme.servicimpl;

import X.AbstractC687310Qqs;
import X.C0G77;
import X.C0G87;
import X.C0GDR;
import X.C0RGA;
import X.C0RHL;
import X.C0RP8;
import X.C0RQJ;
import X.C700060RRh;
import X.C701480RWt;
import X.InterfaceC1357870lKY;
import X.InterfaceC682220Qif;
import X.InterfaceC699710RPy;
import X.InterfaceC701430RWo;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.external.ui.EditConfig;
import com.ss.android.ugc.aweme.services.external.ui.ShareConfig;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LowQualityModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import com.ss.ugc.aweme.creative.RapidRedPacketModel;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS171S0400000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class FlavorHookServiceDefaultHolder {
    public static final FlavorHookServiceDefaultHolder$flavorService$1 LIZ = new InterfaceC699710RPy() { // from class: com.ss.android.ugc.aweme.servicimpl.FlavorHookServiceDefaultHolder$flavorService$1
        @Override // X.InterfaceC699710RPy
        public final boolean LJI(String str, boolean z) {
            return true;
        }

        @Override // X.InterfaceC699710RPy
        public final String LJIJ(int i) {
            return "";
        }

        @Override // X.InterfaceC699710RPy
        public final boolean LJIJI(Effect effect) {
            return false;
        }

        @Override // X.InterfaceC699710RPy
        public final boolean LJJ() {
            return true;
        }

        @Override // X.InterfaceC699710RPy
        public final boolean LJJIFFI(ShortVideoContext shortVideoContext) {
            return true;
        }

        @Override // X.InterfaceC699710RPy
        public final AbstractC687310Qqs LIZ(ObjectContainer diContainer) {
            Intrinsics.checkNotNullParameter(diContainer, "diContainer");
            return null;
        }

        @Override // X.InterfaceC699710RPy
        public final boolean LIZIZ(BaseShortVideoContext baseShortVideoContext) {
            Intrinsics.checkNotNullParameter(baseShortVideoContext, "baseShortVideoContext");
            return true;
        }

        @Override // X.InterfaceC699710RPy
        public final InterfaceC682220Qif LIZJ(Scene scene) {
            Intrinsics.checkNotNullParameter(scene, "scene");
            return null;
        }

        @Override // X.InterfaceC699710RPy
        public final boolean LJFF(ShortVideoContext shortVideoContext) {
            Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
            return false;
        }

        @Override // X.InterfaceC699710RPy
        public final boolean LJIIIIZZ(ShortVideoContext shortVideoContext) {
            Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
            return true;
        }

        @Override // X.InterfaceC699710RPy
        public final boolean LJIIIZ(ShortVideoContext shortVideoContext) {
            Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
            return true;
        }

        @Override // X.InterfaceC699710RPy
        public final C0RGA LJIILJJIL(FragmentActivity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            return null;
        }

        @Override // X.InterfaceC699710RPy
        public final boolean LJIJJ(ShortVideoContext shortVideoContext) {
            Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
            return true;
        }

        @Override // X.InterfaceC699710RPy
        public final boolean LJIJJLI(ShortVideoContext shortVideoContext) {
            Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
            return true;
        }

        @Override // X.InterfaceC699710RPy
        public final void LJIL(ShortVideoContext shortVideoContext) {
            Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        }

        @Override // X.InterfaceC699710RPy
        public final boolean LJII(ShortVideoContext shortVideoContext, Effect effect) {
            Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
            return true;
        }

        @Override // X.InterfaceC699710RPy
        public final void LJ(ShortVideoContext videoContext, EditConfig editConfig) {
            Intrinsics.checkNotNullParameter(videoContext, "videoContext");
            Intrinsics.checkNotNullParameter(editConfig, "editConfig");
        }

        @Override // X.InterfaceC699710RPy
        public final void LJIIJJI(VideoPublishEditModel args, LinkedHashMap<String, String> fieldMap) {
            Intrinsics.checkNotNullParameter(args, "args");
            Intrinsics.checkNotNullParameter(fieldMap, "fieldMap");
        }

        @Override // X.InterfaceC699710RPy
        public final void LJIIL(ObjectContainer diContainer, C0RP8 operationSession) {
            Intrinsics.checkNotNullParameter(diContainer, "diContainer");
            Intrinsics.checkNotNullParameter(operationSession, "operationSession");
        }

        @Override // X.InterfaceC699710RPy
        public final String LJIILL(ShortVideoContext shortVideoContext, String enterMethod) {
            Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            return enterMethod;
        }

        @Override // X.InterfaceC699710RPy
        public final void LJJI(EditConfig editConfig, ShareConfig shareConfig) {
            Intrinsics.checkNotNullParameter(editConfig, "editConfig");
            Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
        }

        @Override // X.InterfaceC699710RPy
        public final void LIZLLL(ShortVideoContext shortVideoContext, Intent data, int i) {
            Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
            Intrinsics.checkNotNullParameter(data, "data");
        }

        @Override // X.InterfaceC699710RPy
        public final void LJIIJ(Activity activity, View rootView, VideoPublishEditModel model) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            Intrinsics.checkNotNullParameter(model, "model");
        }

        @Override // X.InterfaceC699710RPy
        public final void LJIIZILJ(FragmentActivity activity, EventMapBuilder builder, ShortVideoContext shortVideoContext) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(builder, "builder");
            Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        }

        @Override // X.InterfaceC699710RPy
        public final C0G87 LJIILLIIL(ObjectContainer objectContainer, AppCompatActivity activity, C0G77 configure, InterfaceC1357870lKY musicFetcher, C0GDR effectPlatform, List<? extends EffectCategoryModel> defaultCategories) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(configure, "configure");
            Intrinsics.checkNotNullParameter(musicFetcher, "musicFetcher");
            Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
            Intrinsics.checkNotNullParameter(defaultCategories, "defaultCategories");
            return new C0G87(objectContainer, activity, configure, musicFetcher, effectPlatform, defaultCategories, new ALambdaS171S0400000_9(objectContainer, (ObjectContainer) effectPlatform, (C0GDR) configure, (C0G77) defaultCategories, (List<? extends EffectCategoryModel>) 1), new C701480RWt(true, false)) { // from class: X.0G88
                public final Function2<String, C0G6J, Unit> LJIILIIL;

                @Override // X.C0G87
                public final C0G6K LIZ(C0G77 configure2, C0GDR effectPlatform2, InterfaceC1357870lKY musicFetcher2, List defaultCategories2) {
                    Intrinsics.checkNotNullParameter(configure2, "configure");
                    Intrinsics.checkNotNullParameter(effectPlatform2, "effectPlatform");
                    Intrinsics.checkNotNullParameter(musicFetcher2, "musicFetcher");
                    Intrinsics.checkNotNullParameter(defaultCategories2, "defaultCategories");
                    C0G6K c0g6kLIZ = super.LIZ(configure2, effectPlatform2, musicFetcher2, defaultCategories2);
                    Intrinsics.checkNotNull(c0g6kLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.sticker.repository.DefaultStickerRepositoryFactory");
                    Function2<String, C0G6J, Unit> function2 = this.LJIILIIL;
                    if (function2 != null) {
                        function2.invoke(configure2.LIZ, c0g6kLIZ);
                    }
                    return c0g6kLIZ;
                }

                /* JADX WARN: Multi-variable type inference failed */
                {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(configure, "configure");
                    Intrinsics.checkNotNullParameter(musicFetcher, "musicFetcher");
                    Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
                    Intrinsics.checkNotNullParameter(defaultCategories, "defaultCategories");
                    this.LJIILIIL = function2;
                }
            };
        }

        @Override // X.InterfaceC699710RPy
        public final void LJIILIIL(EditReportModel editReportModel, RapidRedPacketModel rapidRedPacketModel, InterfaceC701430RWo rapidShootData, LowQualityModel lowQualityModel, String str, int i, LinkedHashMap<String, String> fieldMap) {
            Intrinsics.checkNotNullParameter(editReportModel, "editReportModel");
            Intrinsics.checkNotNullParameter(rapidShootData, "rapidShootData");
            Intrinsics.checkNotNullParameter(fieldMap, "fieldMap");
        }

        @Override // X.InterfaceC699710RPy
        public final void LJJII(AppCompatActivity activity, ShortVideoContext shortVideoContext, Effect effect, C0RHL stickerApiComponent, C0RQJ reUsePinStickerCallBack, boolean z, Bundle bundle, EffectListResponse effectListResponse, ObjectContainer objectContainer) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
            Intrinsics.checkNotNullParameter(effect, "effect");
            Intrinsics.checkNotNullParameter(stickerApiComponent, "stickerApiComponent");
            Intrinsics.checkNotNullParameter(reUsePinStickerCallBack, "reUsePinStickerCallBack");
            C700060RRh.LJFF(stickerApiComponent, CollectionsKt__CollectionsJVMKt.listOf(effect), true, z, null, 0, reUsePinStickerCallBack, null, true, bundle, effectListResponse, 3512);
        }
    };
}
