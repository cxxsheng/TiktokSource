package com.ss.android.ugc.aweme.search.dynamic.ability.mix;

import X.AbstractC892640YtH;
import X.C1053310dPK;
import X.C1EIE;
import X.C878160YQh;
import X.C889320Ynv;
import X.C889330Ynw;
import X.C889660YoT;
import X.C890430Ypi;
import X.C893960YvP;
import X.InterfaceC868510XvS;
import X.InterfaceC889160Ynf;
import X.InterfaceC889820Yoj;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import androidx.core.app.ComponentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeCollectEventDispatcher;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.dynamic.ability.mix.VideoCommentShareCollectAbility;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.ability.SearchAbilityDispatcher;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ttm.player.MediaPlayer;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class VideoCommentShareCollectAbility extends AbstractC892640YtH {
    public int c;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
    public Function0<Unit> f;

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final String getName() {
        return "VideoCommentShareCollectAbility";
    }

    @Override // X.AbstractC892640YtH
    public final void LJIILIIL() {
        super.LJIILIIL();
        EventBusWrapper.unregister(this);
    }

    public final ItemMobParam LJIILLIIL() {
        C893960YvP c893960YvP = this.b;
        if (c893960YvP != null) {
            return C889660YoT.LJ(c893960YvP);
        }
        return null;
    }

    public final InterfaceC868510XvS LJIJ() {
        DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
        if (dynamicCardContextLJIIJJI != null) {
            return (InterfaceC868510XvS) dynamicCardContextLJIIJJI.LIZ("extra_interact_listener");
        }
        return null;
    }

    @Override // X.AbstractC892640YtH
    public final void LJIILJJIL(SearchAbilityDispatcher owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.LJIILJJIL(owner);
        EventBusWrapper.register(this);
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Function0<Unit> function0 = this.f;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final Aweme LJIILL(int i) {
        SearchDynamicPatch searchDynamicPatchLIZIZ;
        List<Aweme> awemeList;
        C893960YvP c893960YvP = this.b;
        if (c893960YvP == null || (searchDynamicPatchLIZIZ = C889660YoT.LIZIZ(c893960YvP)) == null || (awemeList = searchDynamicPatchLIZIZ.getAwemeList()) == null) {
            return null;
        }
        return (Aweme) CollectionsKt___CollectionsKt.getOrNull(awemeList, i);
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onViewAttachedToWindow(View v) {
        C890430Ypi c890430YpiLJII;
        Intrinsics.checkNotNullParameter(v, "v");
        final Aweme awemeLJIILL = LJIILL(this.c);
        if (awemeLJIILL != null) {
            InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
            if (interfaceC889820YojLJIIJ != null) {
                c890430YpiLJII = interfaceC889820YojLJIIJ.LJII();
            } else {
                c890430YpiLJII = null;
            }
            Activity activity = ViewUtils.getActivity(c890430YpiLJII);
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            ComponentActivity componentActivity = (ComponentActivity) activity;
            final String aid = awemeLJIILL.getAid();
            if (aid != null) {
                this.f = ((IAwemeCollectEventDispatcher) this.e.getValue()).LIZIZ(aid, new C1EIE() { // from class: X.0YnW
                    @Override // X.C1EIE
                    public final void K(String awemeId, boolean z) throws JSONException {
                        String str;
                        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
                        if (z) {
                            str = "video_collect";
                        } else {
                            str = "video_collect_cancel";
                        }
                        VideoCommentShareCollectAbility videoCommentShareCollectAbility = this.a;
                        String str2 = aid;
                        JSONObject jSONObject = new JSONObject();
                        Aweme aweme = awemeLJIILL;
                        jSONObject.put("is_collected", z ? 1 : 0);
                        jSONObject.put("album_id", C1695730u7U.LJIIZILJ(aweme));
                        InterfaceC889820Yoj interfaceC889820YojLJIIJ2 = videoCommentShareCollectAbility.LJIIJ();
                        if (interfaceC889820YojLJIIJ2 != null) {
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("aweme_id", str2);
                            jSONObject2.put("action", str);
                            jSONObject2.put("source", "general");
                            jSONObject2.put(MiPushMessage.KEY_EXTRA, jSONObject);
                            interfaceC889820YojLJIIJ2.sendEvent("searchCardStatusChange", jSONObject2);
                        }
                    }
                }, componentActivity);
            }
        }
    }

    @Subscribe
    public final void onOpenSearchSharePanelEvent(C889330Ynw event) {
        InterfaceC889160Ynf interfaceC889160Ynf;
        InterfaceC889160Ynf interfaceC889160Ynf2;
        String string;
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZJ;
        this.c = i;
        Aweme awemeLJIILL = LJIILL(i);
        if (awemeLJIILL != null && Intrinsics.areEqual(awemeLJIILL.getAid(), event.LIZ)) {
            ItemMobParam itemMobParamLJIILLIIL = LJIILLIIL();
            if (itemMobParamLJIILLIIL != null) {
                itemMobParamLJIILLIIL.LJIL(AFLambdaS353S0000000_1.get$arr$(385));
            }
            JSONObject jSONObject = event.LIZLLL;
            if (jSONObject != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNull(itKeys);
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt = jSONObject.opt(next);
                    if (objOpt == null || (string = objOpt.toString()) == null) {
                        string = "";
                    }
                    linkedHashMap.put(next, string);
                }
                ItemMobParam itemMobParamLJIILLIIL2 = LJIILLIIL();
                if (itemMobParamLJIILLIIL2 != null) {
                    itemMobParamLJIILLIIL2.LJJIIJZLJL = linkedHashMap;
                }
            }
            C878160YQh.LIZ.LIZ(LJIILLIIL());
            if (Intrinsics.areEqual(event.LJ, "social")) {
                InterfaceC868510XvS interfaceC868510XvSLJIJ = LJIJ();
                if ((interfaceC868510XvSLJIJ instanceof InterfaceC889160Ynf) && (interfaceC889160Ynf2 = (InterfaceC889160Ynf) interfaceC868510XvSLJIJ) != null) {
                    interfaceC889160Ynf2.LJFF(event.LIZLLL, awemeLJIILL);
                    return;
                }
                return;
            }
            if (!Intrinsics.areEqual(event.LJ, "") && !Intrinsics.areEqual(event.LJ, LiveAudienceAvatarConfig.DEFAULT)) {
                return;
            }
            InterfaceC868510XvS interfaceC868510XvSLJIJ2 = LJIJ();
            if (!(interfaceC868510XvSLJIJ2 instanceof InterfaceC889160Ynf) || (interfaceC889160Ynf = (InterfaceC889160Ynf) interfaceC868510XvSLJIJ2) == null) {
                return;
            }
            interfaceC889160Ynf.LJII(event.LIZLLL, awemeLJIILL);
        }
    }

    @Subscribe
    public final void onOpenSearchCommentPanelEvent(C889320Ynv event) throws NumberFormatException {
        Integer numValueOf;
        Aweme awemeLJIILL;
        List<User> likeList;
        long j;
        C890430Ypi c890430YpiLJII;
        String strOptString;
        DynamicCardData dynamicCardDataLIZ;
        String string;
        Intrinsics.checkNotNullParameter(event, "event");
        this.c = event.LIZJ;
        DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
        String strOptString2 = null;
        if (dynamicCardContextLJIIJJI != null) {
            numValueOf = Integer.valueOf(dynamicCardContextLJIIJJI.LIZLLL());
        } else {
            numValueOf = null;
        }
        if (TextUtils.equals(String.valueOf(numValueOf), event.LIZIZ) && (awemeLJIILL = LJIILL(event.LIZJ)) != null && Intrinsics.areEqual(awemeLJIILL.getAid(), event.LIZ)) {
            ItemMobParam itemMobParamLJIILLIIL = LJIILLIIL();
            if (itemMobParamLJIILLIIL != null) {
                itemMobParamLJIILLIIL.LJIL(AFLambdaS353S0000000_1.get$arr$(384));
            }
            JSONObject jSONObject = event.LJFF;
            if (jSONObject != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNull(itKeys);
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt = jSONObject.opt(next);
                    if (objOpt == null || (string = objOpt.toString()) == null) {
                        string = "";
                    }
                    linkedHashMap.put(next, string);
                }
                ItemMobParam itemMobParamLJIILLIIL2 = LJIILLIIL();
                if (itemMobParamLJIILLIIL2 != null) {
                    itemMobParamLJIILLIIL2.LJJIIJZLJL = linkedHashMap;
                }
            }
            C878160YQh.LIZ.LIZ(LJIILLIIL());
            C893960YvP c893960YvP = this.b;
            if (c893960YvP != null && (dynamicCardDataLIZ = C889660YoT.LIZ(c893960YvP)) != null) {
                likeList = dynamicCardDataLIZ.getLikeList();
            } else {
                likeList = null;
            }
            CommentService.LIZ.getClass();
            CommentServiceImpl.LLLL().LLIILII();
            try {
                JSONObject jSONObject2 = event.LJFF;
                if (jSONObject2 == null || (strOptString = jSONObject2.optString("comment_show_time")) == null) {
                    strOptString = "0";
                }
                j = Long.parseLong(strOptString);
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.dy.abi.mix1.vid199", "oopseacom1pane", "java/lang/NumberFormatException", ProfileManager.VERSION);
                j = 0;
            }
            Map<String, Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("aweme_first_frame_time", Long.valueOf(j)));
            if (TextUtils.isEmpty(event.LIZLLL)) {
                InterfaceC868510XvS interfaceC868510XvSLJIJ = LJIJ();
                if (interfaceC868510XvSLJIJ != null) {
                    InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
                    if (interfaceC889820YojLJIIJ != null) {
                        c890430YpiLJII = interfaceC889820YojLJIIJ.LJII();
                    } else {
                        c890430YpiLJII = null;
                    }
                    JSONObject jSONObject3 = event.LJFF;
                    if (jSONObject3 != null) {
                        strOptString2 = jSONObject3.optString("enter_method");
                    }
                    interfaceC868510XvSLJIJ.LJJIIJ(c890430YpiLJII, awemeLJIILL, false, strOptString2, mapMutableMapOf);
                    return;
                }
                return;
            }
            Comment comment = new Comment();
            C1053310dPK c1053310dPK = new C1053310dPK();
            c1053310dPK.LIZ = "click_outer_comment";
            comment.setCid(event.LIZLLL);
            mapMutableMapOf.put("comment_mob_by_out", new CommentMobParameters(c1053310dPK));
            InterfaceC868510XvS interfaceC868510XvSLJIJ2 = LJIJ();
            if (interfaceC868510XvSLJIJ2 == null) {
                return;
            }
            JSONObject jSONObject4 = event.LJFF;
            if (jSONObject4 != null) {
                strOptString2 = jSONObject4.optString("enter_method");
            }
            interfaceC868510XvSLJIJ2.LIZLLL(awemeLJIILL, likeList, comment, strOptString2, mapMutableMapOf);
        }
    }
}
