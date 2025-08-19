package com.ss.android.ugc.aweme.base.module.xigua;

import X.C0YE9;
import X.C0YRM;
import X.C1184410gom;
import X.C861140XjZ;
import X.C861980Xkv;
import X.C861990Xkw;
import X.C863910Xo2;
import X.C863940Xo5;
import X.InterfaceC863920Xo3;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.miniapp_api.BdpApiUtils;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.MpClickMobEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes15.dex */
public final class XiGuaEventPresenter extends SearchBasePresenter {
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(34));

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Z() {
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void a0() {
        EventBusWrapper.unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void openXigua(C0YE9 event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        Aweme aweme = getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.equals(str, aid)) {
            ((InterfaceC863920Xo3) this.i.getValue()).LJIJI(getQContext().context(), getAweme());
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void openXigua(C863940Xo5 event) {
        ItemMobParam itemMobParam;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = getAweme();
        if (aweme != null && TextUtils.equals(event.LIZ.getAid(), aweme.getAid()) && event.LIZIZ == 2) {
            View viewRootView = getQContext().getUiManager().rootView();
            Context context = getQContext().context();
            SearchCardParams searchCardParams = this.h;
            if (searchCardParams == null || (itemMobParam = searchCardParams.LIZJ()) == null) {
                ItemMobParam.LJLIL.getClass();
                itemMobParam = new ItemMobParam();
            }
            String str = C1184410gom.LIZ(viewRootView).LJFF;
            int i = event.LIZJ;
            SearchCardParams searchCardParams2 = this.h;
            if (searchCardParams2 != null) {
                numValueOf = Integer.valueOf(searchCardParams2.p);
            } else {
                numValueOf = null;
            }
            C861980Xkv.LIZ(context, aweme, itemMobParam, new C861990Xkw(str, i, numValueOf));
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void openXiguaMiniApp(C863910Xo2 event) {
        String aid;
        ItemMobParam itemMobParamLIZJ;
        String str;
        String aid2;
        String uid;
        String str2;
        String str3;
        String aid3;
        String aid4;
        Integer numValueOf;
        String str4;
        String str5;
        ItemMobParam itemMobParamLIZJ2;
        ItemMobParam itemMobParamLIZJ3;
        Intrinsics.checkNotNullParameter(event, "event");
        String aid5 = event.LIZ.getAid();
        Aweme aweme = getAweme();
        String aid6 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.equals(aid5, aid)) {
            int i = event.LIZJ;
            if (i == 0) {
                SearchCardParams searchCardParams = this.h;
                if (searchCardParams != null) {
                    itemMobParamLIZJ = searchCardParams.LIZJ();
                } else {
                    itemMobParamLIZJ = null;
                }
                boolean zLJI = C0YRM.LJI();
                if (itemMobParamLIZJ != null) {
                    str = itemMobParamLIZJ.LJIIL;
                } else {
                    str = null;
                }
                Aweme aweme2 = getAweme();
                if (aweme2 != null) {
                    aid2 = aweme2.getAid();
                } else {
                    aid2 = null;
                }
                String xiguaAuthorUid = event.LIZ.getXiguaAuthorUid();
                User user = event.LIZIZ;
                if (user != null) {
                    uid = user.getUid();
                } else {
                    uid = null;
                }
                if (itemMobParamLIZJ != null) {
                    str2 = itemMobParamLIZJ.LJFF;
                    str3 = itemMobParamLIZJ.LJII;
                } else {
                    str2 = null;
                    str3 = null;
                }
                Aweme aweme3 = getAweme();
                if (aweme3 != null) {
                    aid3 = aweme3.getAid();
                } else {
                    aid3 = null;
                }
                String strLIZIZ = C0YRM.LIZIZ(str, aid2, zLJI, xiguaAuthorUid, uid, str2, str3, aid3, null);
                Uri.Builder builderBuildUpon = Uri.parse(strLIZIZ).buildUpon();
                String str6 = MicroConstants.Scene.IXIGUA_FULL_SCREEN_PLAYER;
                builderBuildUpon.appendQueryParameter(Scene.SCENE_SERVICE, str6);
                builderBuildUpon.appendQueryParameter("launch_from", "ixigua_full_screen_player");
                builderBuildUpon.appendQueryParameter("location", "head");
                C0YRM.LJ(getQContext().context(), strLIZIZ, C0YRM.LJI());
                MpClickMobEvent mpClickMobEvent = new MpClickMobEvent();
                mpClickMobEvent.LJJI("mp_id", BdpApiUtils.getAppId(strLIZIZ));
                Aweme aweme4 = getAweme();
                if (aweme4 != null) {
                    aid4 = aweme4.getAid();
                } else {
                    aid4 = null;
                }
                mpClickMobEvent.LJJIJIL(aid4);
                mpClickMobEvent.LJJI(Scene.SCENE_SERVICE, str6);
                mpClickMobEvent.LJJIJIIJI("general_search");
                SearchCardParams searchCardParams2 = this.h;
                if (searchCardParams2 != null) {
                    numValueOf = Integer.valueOf(searchCardParams2.p);
                } else {
                    numValueOf = null;
                }
                mpClickMobEvent.LJJLIIJ(numValueOf);
                SearchCardParams searchCardParams3 = this.h;
                if (searchCardParams3 != null && (itemMobParamLIZJ3 = searchCardParams3.LIZJ()) != null) {
                    str4 = itemMobParamLIZJ3.LJIIL;
                } else {
                    str4 = null;
                }
                mpClickMobEvent.LJJLL(str4);
                SearchCardParams searchCardParams4 = this.h;
                if (searchCardParams4 != null && (itemMobParamLIZJ2 = searchCardParams4.LIZJ()) != null) {
                    str5 = itemMobParamLIZJ2.LJFF;
                } else {
                    str5 = null;
                }
                mpClickMobEvent.LJJZ(str5);
                Aweme aweme5 = getAweme();
                if (aweme5 != null) {
                    aid6 = aweme5.getAid();
                }
                mpClickMobEvent.LJLI(aid6);
                mpClickMobEvent.LJJI("position", "head");
                mpClickMobEvent.post();
                C861140XjZ c861140XjZ = (C861140XjZ) getQContext().vmOfManager(C861140XjZ.class);
                if (c861140XjZ != null) {
                    c861140XjZ.al1("click_user", this.h);
                    return;
                }
                return;
            }
            if (i != 1) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("openXiguaMiniApp : ");
            sb.append(event.LIZ.getAid());
            sb.append(" +  _    ");
            Aweme aweme6 = getAweme();
            if (aweme6 != null) {
                aid6 = aweme6.getAid();
            }
            sb.append(aid6);
            StringBuilderCache.release(sb);
            C861140XjZ c861140XjZ2 = (C861140XjZ) getQContext().vmOfManager(C861140XjZ.class);
            if (c861140XjZ2 == null) {
                return;
            }
            c861140XjZ2.al1("click_comment", this.h);
        }
    }
}
