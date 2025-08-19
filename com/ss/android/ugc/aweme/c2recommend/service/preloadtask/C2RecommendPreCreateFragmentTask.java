package com.ss.android.ugc.aweme.c2recommend.service.preloadtask;

import X.C03VR;
import X.C2206401BGx;
import X.C2206531BHk;
import X.InterfaceC2207861BMn;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.c2feed.helper.C2MoveAnimHelper;
import com.ss.android.ugc.aweme.c2feed.helper.EnterMethod;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel;
import com.ss.android.ugc.aweme.c2page.api.IC2LaunchPreloadTask;
import com.ss.android.ugc.aweme.c2page.api.PreloadTaskPriority;
import com.ss.android.ugc.aweme.c2page.common.model.C2PreloadType;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2BottomTabPreCreateFragmentExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendPreRenderAb;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class C2RecommendPreCreateFragmentTask implements IC2LaunchPreloadTask {
    public static volatile C2RecommendPreCreateFragmentTask LIZIZ;

    public static C2RecommendPreCreateFragmentTask LIZJ() {
        if (LIZIZ == null) {
            synchronized (C2RecommendPreCreateFragmentTask.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C2RecommendPreCreateFragmentTask();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2LaunchPreloadTask
    public final int priority() {
        return PreloadTaskPriority.PRE_CREATE_FRAGMENT.getValue();
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2LaunchPreloadTask
    public final void LIZ(Map<String, ? extends Object> paramsMap) {
        final InterfaceC2207861BMn interfaceC2207861BMn;
        Boolean bool;
        boolean zBooleanValue;
        Boolean bool2;
        FragmentActivity fragmentActivity;
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        Object obj = paramsMap.get("preload_viewpager");
        if ((obj instanceof InterfaceC2207861BMn) && (interfaceC2207861BMn = (InterfaceC2207861BMn) obj) != null) {
            Object obj2 = paramsMap.get("should_post_when_pre_create_fragment");
            if (obj2 instanceof Boolean) {
                bool = (Boolean) obj2;
            } else {
                bool = null;
            }
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            Object obj3 = paramsMap.get("filter_first_feed_client_show");
            if ((obj3 instanceof Boolean) && (bool2 = (Boolean) obj3) != null && bool2.booleanValue()) {
                Activity mainActivity = ActivityStack.getMainActivity();
                if ((mainActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) mainActivity) != null) {
                    IMExtKt.setValueSafely(((C2206531BHk) ViewModelProviders.of(fragmentActivity).get(C2206531BHk.class)).b, EnterMethod.IDLE_PRE_CREATE.getMethod());
                    C2PreviewViewModel c2PreviewViewModelLIZ = C03VR.LIZ(fragmentActivity);
                    if (c2PreviewViewModelLIZ != null && (mutableLiveData = c2PreviewViewModelLIZ.f) != null) {
                        mutableLiveData.postValue(Boolean.TRUE);
                    }
                } else {
                    return;
                }
            }
            if (zBooleanValue) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "C2RecommendPreCreateFragmentTask_preload");
                transmitHandler.post(new Runnable() { // from class: X.1BH0
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2MoveAnimHelper c2MoveAnimHelper = C2MoveAnimHelper.LIZ;
                        InterfaceC2207861BMn interfaceC2207861BMn2 = interfaceC2207861BMn;
                        c2MoveAnimHelper.getClass();
                        C2MoveAnimHelper.LJIJJLI(interfaceC2207861BMn2);
                    }
                });
            } else {
                C2MoveAnimHelper.LIZ.getClass();
                C2MoveAnimHelper.LJIJJLI(interfaceC2207861BMn);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2LaunchPreloadTask
    public final boolean LIZIZ(C2PreloadType preloadType, Map<String, ? extends Object> paramsMap) {
        InterfaceC2207861BMn interfaceC2207861BMn;
        Intrinsics.checkNotNullParameter(preloadType, "preloadType");
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        Object obj = paramsMap.get("preload_page");
        String string = null;
        if (obj != null) {
            string = obj.toString();
        }
        int i = C2206401BGx.LIZ[preloadType.ordinal()];
        if (i == 1 ? ((Boolean) C2BottomTabPreCreateFragmentExp.LIZ.getValue()).booleanValue() : i == 2) {
            C2RecommendPreRenderAb.LIZ.getClass();
            if (C2RecommendPreRenderAb.LJFF() && Intrinsics.areEqual(string, "homepage_square")) {
                Object obj2 = paramsMap.get("preload_viewpager");
                if (!(obj2 instanceof InterfaceC2207861BMn) || (interfaceC2207861BMn = (InterfaceC2207861BMn) obj2) == null) {
                    return false;
                }
                C2MoveAnimHelper.LIZ.getClass();
                return C2MoveAnimHelper.LJJIII(interfaceC2207861BMn);
            }
        }
        return false;
    }
}
