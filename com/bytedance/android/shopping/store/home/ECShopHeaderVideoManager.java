package com.bytedance.android.shopping.store.home;

import X.C337620D5h;
import X.C602430NdG;
import X.C602610NdY;
import X.C602620NdZ;
import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.store.common.datachannel.ECSShopSourceMethod;
import com.bytedance.android.ec.store.common.datachannel.ECShopStoreType;
import com.bytedance.android.shopping.api.host.IECVideoHostService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.api.video.AVScene;
import com.facebook.drawee.view.SimpleDraweeView;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes7.dex */
public final class ECShopHeaderVideoManager {
    public String LIZ;
    public String LIZIZ;
    public final List<String> LIZJ = new ArrayList();
    public final List<String> LIZLLL = new ArrayList();
    public final IECVideoHostService LJ;
    public final C602430NdG<Boolean> LJFF;
    public boolean LJI;
    public final C602430NdG<Boolean> LJII;

    public final boolean LIZJ() {
        Boolean value = this.LJFF.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return true;
    }

    public final void LIZLLL() {
        String str = this.LIZ;
        if (str != null) {
            IECVideoHostService iECVideoHostService = this.LJ;
            if (iECVideoHostService != null) {
                iECVideoHostService.muteVideo(str, true);
            }
            if (!LIZJ()) {
                this.LJFF.setValue(Boolean.TRUE);
            }
        }
    }

    public final void LJ() {
        IECVideoHostService iECVideoHostService;
        if (C337620D5h.LIZJ(this.LIZ) && (iECVideoHostService = this.LJ) != null) {
            String str = this.LIZ;
            if (str == null) {
                str = "";
            }
            iECVideoHostService.pauseVideo(str);
        }
    }

    public final void LJIIIIZZ() {
        String str = this.LIZ;
        if (str != null) {
            IECVideoHostService iECVideoHostService = this.LJ;
            if (iECVideoHostService != null) {
                iECVideoHostService.muteVideo(str, false);
            }
            if (LIZJ()) {
                this.LJFF.setValue(Boolean.FALSE);
            }
        }
    }

    public ECShopHeaderVideoManager() {
        IECVideoHostService iECHostVideoService;
        IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class);
        if (iEShoppingHostService != null) {
            iECHostVideoService = iEShoppingHostService.getIECHostVideoService();
        } else {
            iECHostVideoService = null;
        }
        this.LJ = iECHostVideoService;
        C602430NdG<Boolean> c602430NdG = new C602430NdG<>(7, false);
        c602430NdG.setValue(Boolean.TRUE);
        this.LJFF = c602430NdG;
        this.LJII = new C602430NdG<>(7, false);
    }

    public final void LJII() {
        String str = "";
        if (Intrinsics.areEqual(this.LJII.getValue(), Boolean.TRUE) && !this.LJI) {
            IECVideoHostService iECHostVideoService = ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getIECHostVideoService();
            if (iECHostVideoService != null) {
                String str2 = this.LIZ;
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = this.LIZIZ;
                if (str3 != null) {
                    str = str3;
                }
                iECHostVideoService.replayAwemeSource(str2, str);
            }
            this.LJI = true;
            this.LJII.setValue(Boolean.FALSE);
            if (LIZJ()) {
                LIZLLL();
                return;
            } else {
                LJIIIIZZ();
                return;
            }
        }
        if (C337620D5h.LIZJ(this.LIZ)) {
            IECVideoHostService iECVideoHostService = this.LJ;
            if (iECVideoHostService != null) {
                String str4 = this.LIZ;
                if (str4 != null) {
                    str = str4;
                }
                iECVideoHostService.resumeVideo(str);
            }
            if (LIZJ()) {
                LIZLLL();
            } else {
                LJIIIIZZ();
            }
        }
    }

    public final void LJI(ViewGroup videoSceneWrapper) {
        Intrinsics.checkNotNullParameter(videoSceneWrapper, "videoSceneWrapper");
        String str = this.LIZ;
        if (str == null) {
            return;
        }
        IECVideoHostService iECVideoHostService = this.LJ;
        String str2 = "";
        if (iECVideoHostService != null) {
            iECVideoHostService.endVideo(str);
        }
        IECVideoHostService iECVideoHostService2 = this.LJ;
        if (iECVideoHostService2 != null) {
            String str3 = this.LIZ;
            if (str3 != null) {
                str2 = str3;
            }
            iECVideoHostService2.detachVideo(str2, videoSceneWrapper);
        }
    }

    public final void LIZIZ(List<String> videoList) {
        Intrinsics.checkNotNullParameter(videoList, "videoList");
        this.LIZ = (String) CollectionsKt___CollectionsKt.first((List) videoList);
        this.LIZIZ = (String) CollectionsKt___CollectionsKt.first((List) videoList);
        ((ArrayList) this.LIZLLL).addAll(videoList);
        ((ArrayList) this.LIZJ).addAll(videoList);
    }

    public final void LIZ(Context context, ViewGroup videoSceneWrapper, Fragment fragment) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoSceneWrapper, "videoSceneWrapper");
        if (this.LIZ == null) {
            return;
        }
        Activity activityFindActivity = ECUIExtensionsKt.findActivity(context);
        this.LJI = false;
        IECVideoHostService iECVideoHostService = this.LJ;
        if (iECVideoHostService != null) {
            String str = this.LIZ;
            if (str == null) {
                str = "";
            }
            iECVideoHostService.pauseVideo(str);
        }
        C602620NdZ c602620NdZ = C602620NdZ.LIZJ;
        List<String> list = this.LIZLLL;
        String str2 = this.LIZ;
        if (str2 == null) {
            str2 = "";
        }
        C602610NdY c602610NdY = new C602610NdY(ECShopStoreType.STORE, ECSShopSourceMethod.STORE_SHOP_HEAD_INFO);
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(fragment);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        c602620NdZ.LIZJ(activityFindActivity, list, str2, videoSceneWrapper, c602610NdY, btmSDK.createJumpSourceBtmToken("a1.b6269.c51085.d627622", pageFinderVia, null), new ALambdaS898S0100000_14(this, 280));
    }

    public final void LJFF(Context context, ViewGroup videoSceneWrapper, SimpleDraweeView videoCover) {
        Boolean boolValueOf;
        Long duration;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoSceneWrapper, "videoSceneWrapper");
        Intrinsics.checkNotNullParameter(videoCover, "videoCover");
        String str = this.LIZIZ;
        if (str != null && this.LIZ != null) {
            IECVideoHostService iECVideoHostService = this.LJ;
            if (iECVideoHostService != null && (duration = iECVideoHostService.getDuration(str)) != null) {
                duration.longValue();
            }
            IECVideoHostService iECVideoHostService2 = this.LJ;
            if (iECVideoHostService2 != null) {
                String str2 = this.LIZIZ;
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = this.LIZ;
                if (str3 == null) {
                    str3 = "";
                }
                boolValueOf = Boolean.valueOf(iECVideoHostService2.playVideo(context, str2, str3, videoSceneWrapper, true, true, true, new ALambdaS885S0100000_1(videoCover, 25), null, AVScene.SHOP_HEADER));
            } else {
                boolValueOf = null;
            }
            C337620D5h.LJIIIIZZ(boolValueOf);
        }
    }
}
