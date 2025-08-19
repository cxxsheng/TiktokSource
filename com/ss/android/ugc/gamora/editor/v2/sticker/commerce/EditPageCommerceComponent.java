package com.ss.android.ugc.gamora.editor.v2.sticker.commerce;

import X.C0S80;
import X.C2317371Fga;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.shortvideo.AVNationalTask;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.gamora.editor.helper.NationalTaskFetcher;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class EditPageCommerceComponent extends LogicComponent<C0S80> implements C0S80, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final FragmentActivity b;
    public final Lazy c;
    public final EditPageCommerceComponent d;
    public final MutableLiveData<AVNationalTask> e;

    @Override // X.C0S80
    public final MutableLiveData Yk0() {
        return this.e;
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.C0S80
    public final void ii0() {
        EditPageCommerceHelperKt.LIZ(this.a, this.b);
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        Bundle bundle;
        String dynamicRecordActivityInfo;
        ShareContext shareContext;
        Bundle shareRequestBundle;
        super.onCreate();
        MainBusinessContext mainBusinessContext = ((VideoPublishEditModel) this.c.getValue()).getMainBusinessContext();
        if (mainBusinessContext != null && (shareContext = mainBusinessContext.getShareContext()) != null && (shareRequestBundle = shareContext.getShareRequestBundle()) != null) {
            bundle = shareRequestBundle.getBundle("_bytedance_params_extra");
        } else {
            bundle = null;
        }
        MutableLiveData<AVNationalTask> mutableLiveData = this.e;
        FragmentActivity fragmentActivity = this.b;
        mutableLiveData.setValue(NationalTaskFetcher.LIZIZ(bundle, fragmentActivity, fragmentActivity, false));
        AVNationalTask value = this.e.getValue();
        if (value != null && (dynamicRecordActivityInfo = value.getDynamicRecordActivityInfo()) != null) {
            C2317371Fga.LJJI.fetchActivityInfo(dynamicRecordActivityInfo);
        }
    }

    public EditPageCommerceComponent(ObjectContainer diContainer, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = diContainer;
        this.b = activity;
        AVPerformance.a.step("av_video_edit_first_frame", "EditPageCommerceComponent#init");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 963));
        this.d = this;
        this.e = new MutableLiveData<>();
    }
}
