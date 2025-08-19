package com.ss.android.ugc.aweme.profile.tab2.vh.holders;

import X.AbstractC1040350d4Q;
import X.AbstractC1040360d4R;
import X.C0UJZ;
import X.C1020003s3;
import X.C1058010dWu;
import X.C10IY;
import X.C1672530tW4;
import X.C1893830zH0;
import X.C1DX3;
import X.C1DX4;
import X.C1DXJ;
import X.C1DXR;
import X.C1DY5;
import X.C1DYI;
import X.C2261501DWv;
import X.C2261611DXg;
import X.C330901Aa;
import X.C874250YBg;
import X.InterfaceC1331420kdt;
import X.InterfaceC1332560kfj;
import X.InterfaceC961310b0w;
import Y.AConsumerS106S0100000_19;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.interfaces.DraweeController;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.experiment.HolderCornerConfig;
import com.ss.android.ugc.aweme.experiment.ProfileAwemeHolderCornerAbilityExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.PostUnreadNoticeInfo;
import com.ss.android.ugc.aweme.feed.model.PostUnreadUserInfo;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.event.HideNoticeType;
import com.ss.android.ugc.aweme.profile.tab.api.PostAwemeRepo;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class ProfileAwemeHolder extends AbstractC1040360d4R implements InterfaceC1332560kfj {
    public final C1DX3 c;
    public final C1DX4 d;
    public Aweme e;

    @Override // X.InterfaceC1332560kfj
    public final void K0() {
        C1DXR c1dxr = (C1DXR) h2(C1DXR.class);
        if (c1dxr != null) {
            c1dxr.LJJ();
        }
    }

    @Override // X.InterfaceC1332560kfj
    public final boolean k() {
        C1DXR c1dxr = (C1DXR) h2(C1DXR.class);
        if (c1dxr != null) {
            return c1dxr.LJIIJ;
        }
        return false;
    }

    @Override // X.InterfaceC1332560kfj
    public final void LJJLJ() {
        SmartImageView smartImageView;
        C1DXR c1dxr = (C1DXR) h2(C1DXR.class);
        if (c1dxr != null && (smartImageView = c1dxr.LJIIIIZZ) != null) {
            smartImageView.stopAnimation();
        }
    }

    @Override // X.InterfaceC1332560kfj
    public final void LJLLI() {
        SmartImageView smartImageView;
        C1DXR c1dxr = (C1DXR) h2(C1DXR.class);
        if (c1dxr != null && (smartImageView = c1dxr.LJIIIIZZ) != null) {
            smartImageView.startAnimation();
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.1DXg] */
    public final void i2() {
        final C1DXR c1dxr = (C1DXR) h2(C1DXR.class);
        if (c1dxr != null && !C330901Aa.LIZ) {
            if (c1dxr.LJIILJJIL == null) {
                c1dxr.LJIILJJIL = new C874250YBg() { // from class: X.1DXg
                    @Override // X.C874250YBg, X.InterfaceC1893820zGz
                    public final void LIZIZ(SmartImageView smartImageView) {
                        Intrinsics.checkNotNullParameter(smartImageView, "smartImageView");
                        C1DXT c1dxtLIZ = C1DXD.LIZ(c1dxr);
                        if (c1dxtLIZ != null) {
                            C1DXR c1dxr2 = c1dxr;
                            C14F6.LIZJ(c1dxtLIZ.LJIIIIZZ, c1dxtLIZ.LJIIIZ).LJ(c1dxr2.LJIIJJI().getLayoutPosition());
                            c1dxtLIZ.LJJIIJZLJL(c1dxr2.LJIIJJI().getLayoutPosition());
                        }
                        c1dxr.LJIILIIL = null;
                    }

                    @Override // X.InterfaceC1893820zGz
                    public final void LIZ(SmartImageView smartImageView, ImageInfo imageInfo) {
                        Intrinsics.checkNotNullParameter(smartImageView, "smartImageView");
                        C1DXT c1dxtLIZ = C1DXD.LIZ(c1dxr);
                        if (c1dxtLIZ != null) {
                            C1DXR c1dxr2 = c1dxr;
                            C14F6.LIZJ(c1dxtLIZ.LJIIIIZZ, c1dxtLIZ.LJIIIZ).LJIIJ(c1dxr2.LJIIJJI().getLayoutPosition());
                            c1dxtLIZ.LJJIIZ(c1dxr2.LJIIJJI().getLayoutPosition());
                        }
                    }
                };
            }
            C1893830zH0 c1893830zH0 = c1dxr.LJIJ;
            C2261611DXg c2261611DXg = c1dxr.LJIILJJIL;
            Intrinsics.checkNotNull(c2261611DXg);
            c1893830zH0.LIZLLL(c2261611DXg);
            c1dxr.LJIIZILJ.LIZ(new DummyImageDisplayListener() { // from class: X.1DXd
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view, Throwable th) {
                    String message;
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    C1DXT c1dxtLIZ = C1DXD.LIZ(c1dxr);
                    if (c1dxtLIZ != null) {
                        C1DXR c1dxr2 = c1dxr;
                        C14F6.LIZJ(c1dxtLIZ.LJIIIIZZ, c1dxtLIZ.LJIIIZ).LJ(c1dxr2.LJIIJJI().getLayoutPosition());
                        c1dxtLIZ.LJJIIJZLJL(c1dxr2.LJIIJJI().getLayoutPosition());
                    }
                    C1DXR c1dxr3 = c1dxr;
                    if (th != null) {
                        message = th.getMessage();
                    } else {
                        message = null;
                    }
                    c1dxr3.LJJIII(String.valueOf(message));
                    c1dxr.LJIILIIL = null;
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    C1DXT c1dxtLIZ = C1DXD.LIZ(c1dxr);
                    if (c1dxtLIZ != null) {
                        C1DXR c1dxr2 = c1dxr;
                        C14F6.LIZJ(c1dxtLIZ.LJIIIIZZ, c1dxtLIZ.LJIIIZ).LJIIJ(c1dxr2.LJIIJJI().getLayoutPosition());
                        c1dxtLIZ.LJJIIZ(c1dxr2.LJIIJJI().getLayoutPosition());
                    }
                }
            });
        }
    }

    public final String j2() {
        C1DYI c1dyi = (C1DYI) h2(C1DYI.class);
        if (c1dyi != null) {
            Iterator it = ((LinkedHashMap) c1dyi.LJII).values().iterator();
            while (it.hasNext()) {
                String strLJJLIIIIJ = ((C1DY5) it.next()).LJJLIIIIJ();
                if (strLJJLIIIIJ != null) {
                    return strLJJLIIIIJ;
                }
            }
            return null;
        }
        return null;
    }

    @Override // X.InterfaceC1332560kfj
    public final void w0() {
        Animatable animatable;
        DraweeController controller;
        C1DXR c1dxr = (C1DXR) h2(C1DXR.class);
        if (c1dxr != null) {
            SmartImageView smartImageView = c1dxr.LJIIIIZZ;
            if (smartImageView != null && (controller = smartImageView.getController()) != null) {
                animatable = controller.getAnimatable();
            } else {
                animatable = null;
            }
            if (animatable instanceof InterfaceC1331420kdt) {
                ((InterfaceC1331420kdt) animatable).dropCaches();
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAwemePermissionChangedEvent(C1672530tW4 c1672530tW4) {
        Aweme aweme;
        String aid;
        String aid2 = null;
        if (c1672530tW4 != null && (aweme = c1672530tW4.LIZIZ) != null && (aid = aweme.getAid()) != null) {
            Aweme aweme2 = this.e;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            }
            if (!Intrinsics.areEqual(aid, aid2)) {
                return;
            }
            bind(aweme);
        }
    }

    @Override // X.InterfaceC1332560kfj
    public final void setAttached(boolean z) {
        SmartImageView smartImageView;
        C1DXR c1dxr = (C1DXR) h2(C1DXR.class);
        if (c1dxr != null && (smartImageView = c1dxr.LJIIIIZZ) != null) {
            smartImageView.setAttached(z);
        }
    }

    @Override // X.InterfaceC1332560kfj
    public final void setUserVisibleHint(boolean z) {
        SmartImageView smartImageView;
        C1DXR c1dxr = (C1DXR) h2(C1DXR.class);
        if (c1dxr != null && (smartImageView = c1dxr.LJIIIIZZ) != null) {
            smartImageView.setUserVisibleHint(z);
        }
    }

    public final void bind(Aweme aweme) {
        this.e = aweme;
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            ((AbstractC1040350d4Q) it.next()).LJIILLIIL(aweme);
        }
        Aweme aweme2 = this.e;
        if (aweme2 != null) {
            C1DX3 c1dx3 = this.c;
            c1dx3.getClass();
            Lazy lazy = ProfileAwemeHolderCornerAbilityExperiment.LIZIZ;
            if (((HolderCornerConfig) lazy.getValue()).getRightTopEnabled()) {
                c1dx3.LIZ.LIZ(aweme2);
            }
            C1DX4 c1dx4 = this.d;
            c1dx4.getClass();
            if (((HolderCornerConfig) lazy.getValue()).getRightBottomEnabled()) {
                c1dx4.LIZ.LIZ(aweme2);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [S extends X.0b0w, X.0b0w] */
    public final void l2(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.e = aweme;
        AbstractC1040350d4Q abstractC1040350d4QH2 = h2(C1DYI.class);
        if (abstractC1040350d4QH2 != null) {
            abstractC1040350d4QH2.LJIILLIIL(aweme);
        }
        AbstractC1040350d4Q abstractC1040350d4QH22 = h2(C2261501DWv.class);
        if (abstractC1040350d4QH22 != null) {
            abstractC1040350d4QH22.LJIILLIIL(aweme);
        }
        Iterator<T> it = this.a.iterator();
        while (it.hasNext()) {
            AbstractC1040350d4Q abstractC1040350d4Q = (AbstractC1040350d4Q) it.next();
            abstractC1040350d4Q.LIZLLL = abstractC1040350d4Q.LJIJI(aweme);
        }
        AbstractC1040350d4Q abstractC1040350d4QH23 = h2(C1DXJ.class);
        if (abstractC1040350d4QH23 != null) {
            abstractC1040350d4QH23.LJIJJLI();
        }
        h2(C10IY.class);
        Aweme aweme2 = this.e;
        if (aweme2 != null) {
            C1DX3 c1dx3 = this.c;
            c1dx3.getClass();
            if (((HolderCornerConfig) ProfileAwemeHolderCornerAbilityExperiment.LIZIZ.getValue()).getRightTopEnabled()) {
                c1dx3.LIZ.LIZ(aweme2);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onHideUnreadNoticeEvent(C1058010dWu event) {
        String aid;
        String aid2;
        int iIntValue;
        List<PostUnreadUserInfo> unreadCommentUserList;
        int iIntValue2;
        List<PostUnreadUserInfo> unreadDiggUserList;
        Integer unreadDiggCount;
        Integer unreadCommentCount;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = event.LIZ;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            String str = event.LIZJ;
            if (!C1020003s3.LIZ(str, "personal_homepage") && !C1020003s3.LIZ(str, "from_profile_self")) {
                return;
            }
            Aweme aweme2 = this.e;
            if (aweme2 != null) {
                aid2 = aweme2.getAid();
            } else {
                aid2 = null;
            }
            if (!Intrinsics.areEqual(aid, aid2)) {
                return;
            }
            PostUnreadNoticeInfo postUnreadNoticeInfo = aweme.postUnreadNoticeInfo;
            if (postUnreadNoticeInfo != null && (unreadCommentCount = postUnreadNoticeInfo.getUnreadCommentCount()) != null) {
                iIntValue = unreadCommentCount.intValue();
            } else {
                iIntValue = 0;
            }
            PostUnreadNoticeInfo postUnreadNoticeInfo2 = aweme.postUnreadNoticeInfo;
            if (postUnreadNoticeInfo2 != null) {
                unreadCommentUserList = postUnreadNoticeInfo2.getUnreadCommentUserList();
            } else {
                unreadCommentUserList = null;
            }
            PostUnreadNoticeInfo postUnreadNoticeInfo3 = aweme.postUnreadNoticeInfo;
            if (postUnreadNoticeInfo3 != null && (unreadDiggCount = postUnreadNoticeInfo3.getUnreadDiggCount()) != null) {
                iIntValue2 = unreadDiggCount.intValue();
            } else {
                iIntValue2 = 0;
            }
            PostUnreadNoticeInfo postUnreadNoticeInfo4 = aweme.postUnreadNoticeInfo;
            if (postUnreadNoticeInfo4 != null) {
                unreadDiggUserList = postUnreadNoticeInfo4.getUnreadDiggUserList();
            } else {
                unreadDiggUserList = null;
            }
            if (iIntValue <= 0 && unreadCommentUserList == null && iIntValue2 <= 0 && unreadDiggUserList == null) {
                return;
            }
            PostUnreadNoticeInfo postUnreadNoticeInfo5 = aweme.postUnreadNoticeInfo;
            if (postUnreadNoticeInfo5 != null) {
                postUnreadNoticeInfo5.setUnreadCommentCount(0);
            }
            PostUnreadNoticeInfo postUnreadNoticeInfo6 = aweme.postUnreadNoticeInfo;
            if (postUnreadNoticeInfo6 != null) {
                postUnreadNoticeInfo6.setUnreadDiggCount(0);
            }
            int i = event.LIZIZ;
            String aid3 = aweme.getAid();
            if (aid3 != null) {
                HideNoticeType hideNoticeType = HideNoticeType.COMMENT;
                if (i == hideNoticeType.getValue()) {
                    if (unreadCommentUserList != null && (!unreadCommentUserList.isEmpty())) {
                        k2(aid3, hideNoticeType);
                        PostUnreadNoticeInfo postUnreadNoticeInfo7 = aweme.postUnreadNoticeInfo;
                        if (postUnreadNoticeInfo7 != null) {
                            postUnreadNoticeInfo7.setUnreadCommentUserList(null);
                        }
                    }
                } else {
                    HideNoticeType hideNoticeType2 = HideNoticeType.DIGG;
                    if (i == hideNoticeType2.getValue()) {
                        if (unreadDiggUserList != null && (!unreadDiggUserList.isEmpty())) {
                            k2(aid3, hideNoticeType2);
                            PostUnreadNoticeInfo postUnreadNoticeInfo8 = aweme.postUnreadNoticeInfo;
                            if (postUnreadNoticeInfo8 != null) {
                                postUnreadNoticeInfo8.setUnreadDiggUserList(null);
                            }
                        }
                    } else {
                        HideNoticeType hideNoticeType3 = HideNoticeType.ALL;
                        if (i == hideNoticeType3.getValue() && ((unreadCommentUserList != null && (!unreadCommentUserList.isEmpty())) || (unreadDiggUserList != null && (!unreadDiggUserList.isEmpty())))) {
                            k2(aid3, hideNoticeType3);
                            aweme.postUnreadNoticeInfo = null;
                        }
                    }
                }
            }
            bind(aweme);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileAwemeHolder(View itemView, List<? extends AbstractC1040350d4Q<? extends InterfaceC961310b0w>> componentList) {
        super(itemView, componentList);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(componentList, "componentList");
        this.c = new C1DX3();
        this.d = new C1DX4();
    }

    public static void k2(String str, HideNoticeType hideNoticeType) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("aweme_id", str);
            int i = C0UJZ.LIZ[hideNoticeType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    jSONObject.put("clear_type", new JSONArray(new int[]{1, 2}));
                } else {
                    jSONObject.put("clear_type", new JSONArray(new int[]{2}));
                }
            } else {
                jSONObject.put("clear_type", new JSONArray(new int[]{1}));
            }
            PostAwemeRepo postAwemeRepo = new PostAwemeRepo();
            String string = new JSONArray().put(jSONObject).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Observable<BaseResponse> observableObserveOn = postAwemeRepo.LIZ.clearPostNotice(string).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
            observableObserveOn.subscribe(new AConsumerS106S0100000_19((Function1) AFLambdaS407S0000000_48.get$arr$(135), 199), new AConsumerS106S0100000_19((Function1) AFLambdaS383S0000000_25.get$arr$(497), 199), new Action() { // from class: X.1DXH
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.tab2.vh.hol1.pro223", "senhinotreq", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(new RuntimeException(th));
        }
    }
}
