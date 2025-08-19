package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.home;

import X.C039G;
import X.C03LF;
import X.C086X;
import X.C0N6K;
import X.C0N89;
import X.C0N8N;
import X.C0N94;
import X.C0O4K;
import X.C199200ix;
import X.C199300iy;
import X.C587220Mtp;
import X.InterfaceC594940NEz;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.shopping.api.mall.IECNativeHomeContainer;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallPageState;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.component.MCTFMiddleware;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.utils.CategorySettingCenter;
import com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.backview.MallBackViewComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.trafficsupport.livewindow.MallLiveWindowComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.util.MallPopupPageStraightOutHandler;
import com.ss.android.ugc.aweme.commerce.sdk.push.ShoppingMallLowerPriceHandler;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MHFloatLayerComponent extends MallBaseComponent<ViewModel, MHFMiddleware> implements InterfaceC594940NEz {
    public static final /* synthetic */ Collection e;
    public MallBackViewComponent b;
    public MallLiveWindowComponent c;
    public ShoppingMallLowerPriceHandler d;

    static {
        ArrayList arrayList = new ArrayList(10);
        e = arrayList;
        arrayList.add(new C0O4K(101, 0, MallPageState.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, MallPageState.ON_START, false, "onStart"));
        arrayList.add(new C0O4K(103, 0, MallPageState.ON_CREATE_VIEW, false, "onCreateView"));
        arrayList.add(new C0O4K(104, 0, MallPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(105, 0, MallPageState.VISIBILITY_CHANGED, false, "onPageVisibilityChanged"));
        arrayList.add(new C0O4K(106, 0, MallPageState.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(107, 0, MallPageState.ON_PAUSE, false, "onPause"));
        arrayList.add(new C0O4K(108, 0, MallPageState.ON_STOP, false, "onStop"));
        arrayList.add(new C0O4K(109, 0, MallPageState.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(110, 0, MallPageState.ON_DESTROY, false, "onDestroy"));
    }

    @Override // X.InterfaceC594940NEz
    public final C587220Mtp LLIIIL() {
        return null;
    }

    @Override // X.InterfaceC594940NEz
    public final boolean eq() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final Collection<C0O4K<MallPageState>> getComponentMessages() {
        return e;
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent, X.C0O4J
    public final String key() {
        return "MHFloatLayerComponent";
    }

    @Override // X.InterfaceC594940NEz
    public final Fragment H4() {
        return LIZJ();
    }

    @Override // X.InterfaceC594940NEz
    public final Fragment ft() {
        return LIZJ();
    }

    @Override // X.InterfaceC594940NEz
    public final Map<String, Object> getPageInfo() {
        return LIZLLL().LIZJ();
    }

    @Override // X.InterfaceC594940NEz
    public final Fragment hD() {
        return LIZLLL().LJIIIZ;
    }

    @Override // X.InterfaceC594940NEz
    public final boolean lS() {
        return LIZLLL().LJII();
    }

    @Override // X.InterfaceC594940NEz
    public final View LLLLIIL() {
        IECNativeHomeContainer iECNativeHomeContainer;
        ActivityResultCaller activityResultCaller = LIZLLL().LJIIIZ;
        if (!(activityResultCaller instanceof IECNativeHomeContainer) || (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) == null) {
            return null;
        }
        return iECNativeHomeContainer.LLLLIIL();
    }

    @Override // X.InterfaceC594940NEz
    public final void Yd(String dialogKey) {
        Intrinsics.checkNotNullParameter(dialogKey, "dialogKey");
        MallLiveWindowComponent mallLiveWindowComponent = LIZLLL().LIZJ;
        if (mallLiveWindowComponent != null) {
            mallLiveWindowComponent.LJIILL(dialogKey);
        }
    }

    @Override // X.InterfaceC594940NEz
    public final void t9(Map<String, Object> data) {
        IECNativeHomeContainer iECNativeHomeContainer;
        Intrinsics.checkNotNullParameter(data, "data");
        ActivityResultCaller activityResultCaller = LIZLLL().LJIIIZ;
        if ((activityResultCaller instanceof IECNativeHomeContainer) && (iECNativeHomeContainer = (IECNativeHomeContainer) activityResultCaller) != null) {
            iECNativeHomeContainer.z6(data);
        }
        MallLiveWindowComponent mallLiveWindowComponent = LIZLLL().LIZJ;
        if (mallLiveWindowComponent != null) {
            mallLiveWindowComponent.LJIIIZ(data);
        }
        MallPopupPageStraightOutHandler mallPopupPageStraightOutHandler = LIZLLL().LJIIZILJ;
        if (mallPopupPageStraightOutHandler != null) {
            mallPopupPageStraightOutHandler.LJIIIIZZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponent
    public final void LJ(int i, Bundle bundle, C039G c039g) {
        C0N6K c0n6k;
        ShoppingMallLowerPriceHandler shoppingMallLowerPriceHandler;
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<C086X> mutableLiveData2;
        IInnerPushService iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin;
        if (i == 101) {
            MallBackViewComponent mallBackViewComponent = new MallBackViewComponent(this, "bottom");
            this.b = mallBackViewComponent;
            LIZLLL().LIZLLL = mallBackViewComponent;
            MallBackViewComponent mallBackViewComponent2 = this.b;
            if (mallBackViewComponent2 != null) {
                mallBackViewComponent2.onCreate();
            }
            MallLiveWindowComponent mallLiveWindowComponent = new MallLiveWindowComponent(this, "bottom");
            this.c = mallLiveWindowComponent;
            LIZLLL().LIZJ = mallLiveWindowComponent;
            MallLiveWindowComponent mallLiveWindowComponent2 = this.c;
            if (mallLiveWindowComponent2 != null) {
                mallLiveWindowComponent2.onCreate();
            }
            this.d = new ShoppingMallLowerPriceHandler();
            int iLIZ = C199200ix.LIZ();
            int iLIZ2 = C199300iy.LIZ();
            ShoppingMallLowerPriceHandler shoppingMallLowerPriceHandler2 = this.d;
            if (shoppingMallLowerPriceHandler2 != null) {
                shoppingMallLowerPriceHandler2.setShouldOpenPush(iLIZ);
            }
            if (iLIZ2 == 0) {
                ShoppingMallLowerPriceHandler shoppingMallLowerPriceHandler3 = this.d;
                if (shoppingMallLowerPriceHandler3 != null) {
                    shoppingMallLowerPriceHandler3.setPlanParams("default");
                }
            } else {
                ShoppingMallLowerPriceHandler shoppingMallLowerPriceHandler4 = this.d;
                if (shoppingMallLowerPriceHandler4 != null) {
                    shoppingMallLowerPriceHandler4.setPlanParams("downgrade");
                }
            }
            if (iLIZ != 0) {
                ShoppingMallLowerPriceHandler shoppingMallLowerPriceHandler5 = this.d;
                if (shoppingMallLowerPriceHandler5 != null) {
                    shoppingMallLowerPriceHandler5.setInMall(true);
                }
                ShoppingMallLowerPriceHandler shoppingMallLowerPriceHandler6 = this.d;
                if (shoppingMallLowerPriceHandler6 != null && (iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin = InnerPushService.createIInnerPushServicebyMonsterPlugin(false)) != null) {
                    iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin.registerInnerPushHandler(shoppingMallLowerPriceHandler6);
                }
            }
            MCTFMiddleware mCTFMiddleware = LIZLLL().LJIIIIZZ;
            if (mCTFMiddleware != null && (mutableLiveData2 = mCTFMiddleware.LJIJI) != null) {
                mutableLiveData2.observe(LIZJ(), new C03LF(new ALambdaS898S0100000_14(this, 542)));
            }
            MCTFMiddleware mCTFMiddleware2 = LIZLLL().LJIIIIZZ;
            if (mCTFMiddleware2 != null && (mutableLiveData = mCTFMiddleware2.LJIILIIL) != null) {
                mutableLiveData.observe(LIZJ(), new C03LF(new ALambdaS898S0100000_14(this, 543)));
                return;
            }
            return;
        }
        if (i == 102) {
            if (LIZLLL().LJII() && (shoppingMallLowerPriceHandler = this.d) != null) {
                shoppingMallLowerPriceHandler.setInMall(true);
                return;
            }
            return;
        }
        if (i == 103) {
            return;
        }
        if (i == 104) {
            MallBackViewComponent mallBackViewComponent3 = this.b;
            if (mallBackViewComponent3 != null) {
                mallBackViewComponent3.LJIILL();
            }
            MallLiveWindowComponent mallLiveWindowComponent3 = this.c;
            if (mallLiveWindowComponent3 != null) {
                mallLiveWindowComponent3.LJIIL();
                return;
            }
            return;
        }
        if (i == 105) {
            if (CategorySettingCenter.LIZ() && (c039g instanceof C0N6K) && (c0n6k = (C0N6K) c039g) != null) {
                C0N94 c0n94 = c0n6k.LIZIZ;
                boolean z = c0n6k.LIZ;
                if (c0n94 instanceof C0N8N) {
                    MallBackViewComponent mallBackViewComponent4 = this.b;
                    if (mallBackViewComponent4 != null) {
                        mallBackViewComponent4.LJIILJJIL(z);
                    }
                    MallLiveWindowComponent mallLiveWindowComponent4 = this.c;
                    if (mallLiveWindowComponent4 != null) {
                        mallLiveWindowComponent4.LJIIJJI(z);
                    }
                    ShoppingMallLowerPriceHandler shoppingMallLowerPriceHandler7 = this.d;
                    if (shoppingMallLowerPriceHandler7 != null) {
                        shoppingMallLowerPriceHandler7.setInMall(z);
                        return;
                    }
                    return;
                }
                if (!(c0n94 instanceof C0N89)) {
                    return;
                }
                MallBackViewComponent mallBackViewComponent5 = this.b;
                if (mallBackViewComponent5 != null) {
                    mallBackViewComponent5.LJIIIIZZ(z);
                }
                MallLiveWindowComponent mallLiveWindowComponent5 = this.c;
                if (mallLiveWindowComponent5 != null) {
                    mallLiveWindowComponent5.LJII(z);
                }
                ShoppingMallLowerPriceHandler shoppingMallLowerPriceHandler8 = this.d;
                if (shoppingMallLowerPriceHandler8 == null) {
                    return;
                }
                shoppingMallLowerPriceHandler8.setInMall(z);
                return;
            }
            return;
        }
        if (i == 106) {
            if (LIZLLL().LJII()) {
                MallLiveWindowComponent mallLiveWindowComponent6 = this.c;
                if (mallLiveWindowComponent6 != null) {
                    mallLiveWindowComponent6.LJIIJ();
                }
                ShoppingMallLowerPriceHandler shoppingMallLowerPriceHandler9 = this.d;
                if (shoppingMallLowerPriceHandler9 != null) {
                    shoppingMallLowerPriceHandler9.setInMall(true);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 107) {
            MallLiveWindowComponent mallLiveWindowComponent7 = this.c;
            if (mallLiveWindowComponent7 != null && !mallLiveWindowComponent7.LJIIIZ) {
                mallLiveWindowComponent7.LJIILIIL(true);
            }
            ShoppingMallLowerPriceHandler shoppingMallLowerPriceHandler10 = this.d;
            if (shoppingMallLowerPriceHandler10 != null) {
                shoppingMallLowerPriceHandler10.setInMall(false);
                return;
            }
            return;
        }
        if (i == 108) {
            MallBackViewComponent mallBackViewComponent6 = this.b;
            if (mallBackViewComponent6 != null) {
                mallBackViewComponent6.LJIILIIL();
            }
            ShoppingMallLowerPriceHandler shoppingMallLowerPriceHandler11 = this.d;
            if (shoppingMallLowerPriceHandler11 != null) {
                shoppingMallLowerPriceHandler11.setInMall(false);
                return;
            }
            return;
        }
        if (i == 109) {
            MallBackViewComponent mallBackViewComponent7 = this.b;
            if (mallBackViewComponent7 != null) {
                mallBackViewComponent7.LJIIJ();
                return;
            }
            return;
        }
        if (i == 110) {
            MallBackViewComponent mallBackViewComponent8 = this.b;
            if (mallBackViewComponent8 != null) {
                mallBackViewComponent8.onDestroy();
            }
            MallLiveWindowComponent mallLiveWindowComponent8 = this.c;
            if (mallLiveWindowComponent8 != null) {
                mallLiveWindowComponent8.onDestroy();
            }
        }
    }
}
