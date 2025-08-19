package com.ss.android.ugc.aweme.teen;

import X.C0RHL;
import X.C0RNJ;
import X.C680150QfK;
import X.C680170QfM;
import X.C694510R5y;
import X.C700060RRh;
import X.InterfaceC383470Ety;
import X.InterfaceC687550QrG;
import X.InterfaceC692260Qyr;
import Y.AObjectS286S0100000_16;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.UIRootComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.sticker.presenter.IStickerModule;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class TeenRecordUIRootComponent extends UIRootComponent<InterfaceC692260Qyr> implements InterfaceC692260Qyr {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final ShortVideoContext a;
    public final Bundle b;
    public final C680150QfK c;
    public final C680150QfK d;
    public Pair<? extends MultiEditVideoStatusRecordData, ? extends AVMusic> e;
    public final String f;
    public final TeenRecordUIRootComponent g;
    public final C694510R5y<Pair<MultiEditVideoStatusRecordData, AVMusic>> h;

    @Override // com.bytedance.als.UIRootComponent
    public final int layoutId() {
        return R.layout.__res_0x7f0d2e98;
    }

    @Override // com.bytedance.als.UIRootComponent
    public final int viewId() {
        return R.id.vo4;
    }

    @Override // X.InterfaceC692260Qyr
    public final C694510R5y<Pair<MultiEditVideoStatusRecordData, AVMusic>> Qd0() {
        return this.h;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.g;
    }

    @Override // com.bytedance.als.UIRootComponent
    public final void buildUIComponents() {
        UIRootComponent.data$default(this, this, null, AFLambdaS371S0000000_16.get$arr$(408), 1, null);
        UIRootComponent.attach$default(this, this, null, new ALambdaS900S0100000_16(this, 925), 1, null);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
        open();
        this.h.observe(this, new AObjectS286S0100000_16(this, 491));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TeenRecordUIRootComponent.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(TeenRecordUIRootComponent.class, "stickerApiComponent", "getStickerApiComponent()Lcom/ss/android/ugc/gamora/recorder/sticker/sticker_core/StickerApiComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onResume() {
        String effectId;
        super.onResume();
        Pair<? extends MultiEditVideoStatusRecordData, ? extends AVMusic> pair = this.e;
        if (pair != null) {
            Effect effectLIZLLL = C700060RRh.LIZLLL((IStickerModule) this.d.getValue(this, i[1]));
            if (effectLIZLLL != null) {
                effectId = effectLIZLLL.getEffectId();
            } else {
                effectId = null;
            }
            s0(effectId, pair);
        }
    }

    public final void s0(String str, Pair pair) {
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordData;
        AVMusic aVMusic;
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getActivity(), "//teen_mode_only/creation/edit");
        smartRouteBuildRoute.withParam("creation_id", this.a.F);
        if (pair != null) {
            multiEditVideoStatusRecordData = (MultiEditVideoStatusRecordData) pair.getFirst();
        } else {
            multiEditVideoStatusRecordData = null;
        }
        if (!(multiEditVideoStatusRecordData instanceof Parcelable)) {
            multiEditVideoStatusRecordData = null;
        }
        smartRouteBuildRoute.withParam("record_data", (Parcelable) multiEditVideoStatusRecordData);
        if (pair != null) {
            aVMusic = (AVMusic) pair.getSecond();
        } else {
            aVMusic = null;
        }
        smartRouteBuildRoute.withParam("extra_auto_edit_music_object", aVMusic);
        smartRouteBuildRoute.withParam("extract_model", this.a.b.B);
        smartRouteBuildRoute.withParam("record_effect_id", str);
        String str2 = C0RNJ.LIZ;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        smartRouteBuildRoute.withParam("enter_from", str2);
        String str4 = C0RNJ.LIZIZ;
        if (str4 == null) {
            str4 = "";
        }
        smartRouteBuildRoute.withParam("shoot_entrance", str4);
        String str5 = C0RNJ.LIZJ;
        if (str5 != null) {
            str3 = str5;
        }
        smartRouteBuildRoute.withParam("from_group_id", str3);
        String str6 = this.a.B;
        if (str6 == null) {
            str6 = this.f;
        }
        smartRouteBuildRoute.withParam("go_home_after_publish_success", str6);
        smartRouteBuildRoute.withParam("extra_request_code", 12345);
        smartRouteBuildRoute.withAnimation(0, 0);
        smartRouteBuildRoute.open(12345);
        this.e = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenRecordUIRootComponent(ObjectContainer diContainer, TeenRecordScene groupSceneContainer, ShortVideoContext shortVideoContext, Bundle bundle) {
        super(diContainer, groupSceneContainer);
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(groupSceneContainer, "groupSceneContainer");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.a = shortVideoContext;
        this.b = bundle;
        this.c = C680170QfM.LIZ(getDiContainer(), InterfaceC687550QrG.class);
        this.d = C680170QfM.LIZ(getDiContainer(), C0RHL.class);
        this.f = "0";
        this.g = this;
        new MutableLiveData();
        this.h = new C694510R5y<>();
    }
}
