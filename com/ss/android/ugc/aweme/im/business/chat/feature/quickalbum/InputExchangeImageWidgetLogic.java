package com.ss.android.ugc.aweme.im.business.chat.feature.quickalbum;

import X.C1717080ufv;
import X.C1717500ugb;
import X.C1866920yZb;
import X.C1881410ywy;
import X.C969760bEZ;
import X.InterfaceC13334053p;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.bytedance.im.core.proto.ReferenceInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.entrances.PlusPanelWidgetApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.quickreply.QuickReplyApi;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.OnlySeeOnceServiceLogic;
import com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgApi;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.MsgRefInfoWrapper;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.NestedRipsLogic;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class InputExchangeImageWidgetLogic extends NestedRipsLogic<C969760bEZ> implements InterfaceC13334053p {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty albumQuickSendApi$delegate;
    public final ReadOnlyProperty drawerApi$delegate;
    public final ReadOnlyProperty onlySeeOnceApi$delegate;
    public final ReadOnlyProperty plusPanelApi$delegate;
    public final ReadOnlyProperty quickReplyApi$delegate;
    public final ReadOnlyProperty refApi$delegate;
    public final Lazy sessionInfo$delegate;

    private final QuickReplyApi getQuickReplyApi() {
        return (QuickReplyApi) this.quickReplyApi$delegate.getValue(this, $$delegatedProperties[4]);
    }

    private final RefMsgApi getRefApi() {
        return (RefMsgApi) this.refApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    public final AlbumQuickSendApi getAlbumQuickSendApi() {
        return (AlbumQuickSendApi) this.albumQuickSendApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final InputDrawerApi getDrawerApi() {
        return (InputDrawerApi) this.drawerApi$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final OnlySeeOnceServiceLogic getOnlySeeOnceApi() {
        return (OnlySeeOnceServiceLogic) this.onlySeeOnceApi$delegate.getValue(this, $$delegatedProperties[5]);
    }

    public final PlusPanelWidgetApi getPlusPanelApi() {
        return (PlusPanelWidgetApi) this.plusPanelApi$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final SessionInfo getSessionInfo() {
        return (SessionInfo) this.sessionInfo$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        LiveData<List<MediaModel>> liveDataExposeState = getAlbumQuickSendApi().exposeState();
        if (liveDataExposeState != null) {
            liveDataExposeState.observe((LifecycleOwner) getInjectionAware().get(LifecycleOwner.class, null), new C1881410ywy(new ALambdaS918S0100000_34(this, 406)));
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InputExchangeImageWidgetLogic.class, "plusPanelApi", "getPlusPanelApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/entrances/PlusPanelWidgetApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InputExchangeImageWidgetLogic.class, "drawerApi", "getDrawerApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/input/drawer/InputDrawerApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InputExchangeImageWidgetLogic.class, "albumQuickSendApi", "getAlbumQuickSendApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/quickalbum/AlbumQuickSendApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InputExchangeImageWidgetLogic.class, "refApi", "getRefApi()Lcom/ss/android/ugc/aweme/im/business/refmsgpage/RefMsgApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InputExchangeImageWidgetLogic.class, "quickReplyApi", "getQuickReplyApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/quickreply/QuickReplyApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(InputExchangeImageWidgetLogic.class, "onlySeeOnceApi", "getOnlySeeOnceApi()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/OnlySeeOnceServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl6);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // X.InterfaceC13334053p
    public void onMultiViewClick(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        getPlusPanelApi().performClick(true);
    }

    @Override // X.InterfaceC13334053p
    public void onSendBtnClick(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        sendImage(context, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InputExchangeImageWidgetLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.sessionInfo$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 323));
        this.plusPanelApi$delegate = getInjectionAware().LJIIIZ(this, PlusPanelWidgetApi.class, null);
        this.drawerApi$delegate = getInjectionAware().LJIIIZ(this, InputDrawerApi.class, null);
        this.albumQuickSendApi$delegate = getInjectionAware().LJIIIZ(this, AlbumQuickSendApi.class, null);
        this.refApi$delegate = getInjectionAware().LJIIIZ(this, RefMsgApi.class, null);
        this.quickReplyApi$delegate = getInjectionAware().LJIIIZ(this, QuickReplyApi.class, null);
        this.onlySeeOnceApi$delegate = getInjectionAware().LJI(this, OnlySeeOnceServiceLogic.class, null);
    }

    @Override // X.InterfaceC13334053p
    public void onOnceSeeItemClick(View originView, View clickedView) {
        boolean z;
        Intrinsics.checkNotNullParameter(originView, "originView");
        Intrinsics.checkNotNullParameter(clickedView, "clickedView");
        Context context = originView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (clickedView.getId() == R.id.k_r_res_0x7f0a4cc8) {
            z = true;
        } else {
            z = false;
        }
        sendImage(context, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void sendImage(Context context, boolean z) {
        List<MediaModel> value;
        boolean z2;
        int i;
        boolean z3;
        C1717500ugb value2;
        String str;
        boolean z4;
        C1717500ugb value3;
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1866920yZb.LIZ(context)) {
            return;
        }
        LiveData<List<MediaModel>> liveDataExposeState = getAlbumQuickSendApi().exposeState();
        if (liveDataExposeState != null) {
            value = liveDataExposeState.getValue();
        } else {
            value = null;
        }
        OnlySeeOnceServiceLogic onlySeeOnceApi = getOnlySeeOnceApi();
        boolean z5 = false;
        if (onlySeeOnceApi != null && onlySeeOnceApi.LJIILLIIL()) {
            z2 = true;
        } else {
            z2 = false;
        }
        C969760bEZ c969760bEZ = (C969760bEZ) getState();
        if (c969760bEZ != null) {
            i = c969760bEZ.c;
        } else {
            i = 0;
        }
        if (value != null && !value.isEmpty()) {
            if (i == 2) {
                getAlbumQuickSendApi().enterEditPage();
            } else if (!getRefApi().hasRefMsg() && !getQuickReplyApi().hasContent()) {
                AlbumQuickSendApi albumQuickSendApi = getAlbumQuickSendApi();
                if (i == 1) {
                    z5 = true;
                }
                albumQuickSendApi.sendSelectedImage(z2, z5, null);
            } else if (getRefApi().generateRefMsgInfo(new int[0]) != null) {
                C1717080ufv c1717080ufv = MsgRefInfoWrapper.Companion;
                ReferenceInfo referenceInfoGenerateRefMsgInfo = getRefApi().generateRefMsgInfo(new int[0]);
                c1717080ufv.getClass();
                MsgRefInfoWrapper msgRefInfoWrapperLIZJ = C1717080ufv.LIZJ(referenceInfoGenerateRefMsgInfo);
                AlbumQuickSendApi albumQuickSendApi2 = getAlbumQuickSendApi();
                if (i == 1) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                albumQuickSendApi2.sendSelectedImage(z2, z4, msgRefInfoWrapperLIZJ);
                LiveData<C1717500ugb> exposureState = getDrawerApi().getExposureState();
                if (exposureState == null || (value3 = exposureState.getValue()) == null || (str2 = value3.LIZ) == null || str2.length() == 0) {
                    getRefApi().onMsgSend();
                    getRefApi().clear(false);
                }
            } else {
                C1717080ufv c1717080ufv2 = MsgRefInfoWrapper.Companion;
                ExternalRefInfo externalRefInfoGenerateExternalRefInfo = getQuickReplyApi().generateExternalRefInfo();
                c1717080ufv2.getClass();
                MsgRefInfoWrapper msgRefInfoWrapperLIZLLL = C1717080ufv.LIZLLL(externalRefInfoGenerateExternalRefInfo);
                AlbumQuickSendApi albumQuickSendApi3 = getAlbumQuickSendApi();
                if (i == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                albumQuickSendApi3.sendSelectedImage(z2, z3, msgRefInfoWrapperLIZLLL);
                LiveData<C1717500ugb> exposureState2 = getDrawerApi().getExposureState();
                if (exposureState2 == null || (value2 = exposureState2.getValue()) == null || (str = value2.LIZ) == null || str.length() == 0) {
                    getQuickReplyApi().clear(true);
                }
            }
            setState(AFLambdaS381S0000000_23.get$arr$(228));
        }
    }
}
