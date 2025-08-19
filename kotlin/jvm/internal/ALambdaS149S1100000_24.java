package kotlin.jvm.internal;

import X.C1041510d6I;
import X.C1050030dK2;
import X.C1050140dKD;
import X.C1052020dNF;
import X.C1175010gZc;
import X.C1680806bL;
import X.C1835810xlQ;
import X.C19818112Zc;
import X.C602602Gn;
import X.InterfaceC1034670cvG;
import X.InterfaceC1050200dKJ;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardFetchResponse;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.feedguide.friendinteraction.ui.FriendFeedEmojiBar;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.search.common.ECSearchFragment;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes18.dex */
public class ALambdaS149S1100000_24 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS149S1100000_24 aLambdaS149S1100000_24, Object obj) {
        ((Bundle) obj).putSerializable(aLambdaS149S1100000_24.s0, (Serializable) aLambdaS149S1100000_24.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS149S1100000_24 aLambdaS149S1100000_24, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch card error: from:");
        sb.append(aLambdaS149S1100000_24.s0);
        sb.append(", ");
        sb.append(th.getMessage());
        CrashlyticsWrapper.log(4, "AlienCardTemplateModel", StringBuilderCache.release(sb));
        InterfaceC1034670cvG interfaceC1034670cvG = (InterfaceC1034670cvG) aLambdaS149S1100000_24.l1;
        if (interfaceC1034670cvG != null) {
            interfaceC1034670cvG.onFailure(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS149S1100000_24 aLambdaS149S1100000_24, Object obj) {
        SharePackage sharePackage = (SharePackage) obj;
        if (sharePackage != null) {
            sharePackage.getExtras().putString(Scene.SCENE_SERVICE, aLambdaS149S1100000_24.s0);
            sharePackage.getExtras().putBoolean("show_success_toast", true);
            sharePackage.getExtras().putBoolean("hideToast", true);
            sharePackage.getExtras().putBoolean("is_fast_show_tips", true);
            ((Function1) aLambdaS149S1100000_24.l1).invoke(sharePackage);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS149S1100000_24 aLambdaS149S1100000_24, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRequestSmartEmoji error ");
        sb.append(th.getMessage());
        String strRelease = StringBuilderCache.release(sb);
        Intrinsics.checkNotNull(th);
        IMLog.LIZLLL("FriendFeedEmojiBar", strRelease, th);
        new ArrayList();
        ((FriendFeedEmojiBar) aLambdaS149S1100000_24.l1).LIZLLL(false, aLambdaS149S1100000_24.s0, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS149S1100000_24 aLambdaS149S1100000_24, Object obj) {
        Aweme awemeLIZIZ;
        String str;
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        CommentRoot<?> commentRoot = ((C1041510d6I) aLambdaS149S1100000_24.l1).LIZJ;
        if (commentRoot != null) {
            awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
        } else {
            awemeLIZIZ = null;
        }
        bizData.setCreationId(UUID.randomUUID().toString());
        bizData.getCoreTrackParams().put("comment_guide_type", ((C1041510d6I) aLambdaS149S1100000_24.l1).LJ.getValue());
        bizData.passThrough(new ALambdaS497S0200000_24((C1041510d6I) aLambdaS149S1100000_24.l1, awemeLIZIZ, 42));
        if (((C1041510d6I) aLambdaS149S1100000_24.l1).LIZLLL) {
            str = "comment_message_guide";
        } else {
            str = "comment_btn";
        }
        bizData.setShootWay(str);
        bizData.setEnterFrom(aLambdaS149S1100000_24.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS149S1100000_24 aLambdaS149S1100000_24, Object obj) {
        Fragment fragmentUV;
        C1175010gZc c1175010gZc;
        View view = (View) obj;
        Uri.Builder builderBuildUpon = Uri.parse(aLambdaS149S1100000_24.s0).buildUpon();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        Fragment containerFragment = ((ECSearchFragment) aLambdaS149S1100000_24.l1).getContainerFragment();
        Context context = null;
        if ((containerFragment instanceof C1175010gZc) && (c1175010gZc = (C1175010gZc) containerFragment) != null) {
            fragmentUV = c1175010gZc.uV();
        } else {
            fragmentUV = null;
        }
        PageFinder pageFinderVia = PageFinder.via(fragmentUV);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken("c85765.d817327", pageFinderVia, null);
        if (StringExtKt.isNotNullOrEmpty(strCreateJumpSourceBtmToken)) {
            builderBuildUpon.appendQueryParameter("source_btm_token", strCreateJumpSourceBtmToken);
        }
        if (view != null) {
            context = view.getContext();
        }
        SmartRouter.buildRoute(context, builderBuildUpon.build().toString()).open();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParamIfNotNull("btm", "c85765.d817327");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ecom_module_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.common.ECSearchFragment", "com.ss.android.ugc.aweme.search.common.ECSearchFragment$updateEditActionConfigForEcomTool$actionExtra$1$1", "invoke", "(Landroid/view/View;)V", "0");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS149S1100000_24 aLambdaS149S1100000_24, Object obj) {
        C1050140dKD c1050140dKD;
        List list = (List) obj;
        Intrinsics.checkNotNullParameter(list, "list");
        C1050030dK2 c1050030dK2 = (C1050030dK2) aLambdaS149S1100000_24.l1;
        String str = aLambdaS149S1100000_24.s0;
        c1050030dK2.getClass();
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                Object next = it.next();
                if ((next instanceof InterfaceC1050200dKJ) && Intrinsics.areEqual(((InterfaceC1050200dKJ) next).LIZIZ().getCid(), str)) {
                    ((C1050030dK2) aLambdaS149S1100000_24.l1).LJII.add(aLambdaS149S1100000_24.s0);
                    break;
                }
            } else {
                DmtToast.makeNeutralToast(((C1050030dK2) aLambdaS149S1100000_24.l1).LIZ.LIZ.getContext(), R.string.__res_0x7f11025b, 0).show();
                break;
            }
        }
        C1050030dK2 c1050030dK22 = (C1050030dK2) aLambdaS149S1100000_24.l1;
        RecyclerView.Adapter adapter = c1050030dK22.LIZLLL;
        if (adapter != null) {
            List<Object> items = c1050030dK22.LIZ.LJ.getItems();
            if (!items.isEmpty() && (c1050140dKD = ((C1050030dK2) aLambdaS149S1100000_24.l1).LIZ.LJIIIIZZ) != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(items);
                int iLIZ = C602602Gn.LIZ(items, new ALambdaS497S0200000_24((C1050030dK2) aLambdaS149S1100000_24.l1, c1050140dKD, 50));
                if (iLIZ != -1) {
                    arrayList.addAll(iLIZ + 1, list);
                    ((C1050030dK2) aLambdaS149S1100000_24.l1).LJ.LLILIL(arrayList);
                    C1680806bL.LIZ(adapter, items, arrayList);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS149S1100000_24 aLambdaS149S1100000_24, Object obj) {
        AwemeRawAd awemeRawAdLIZIZ;
        String id;
        C1835810xlQ c1835810xlQ = (C1835810xlQ) obj;
        if (c1835810xlQ == null || c1835810xlQ.LIZ == 0) {
            Aweme aweme = (Aweme) aLambdaS149S1100000_24.l1;
            String str = aLambdaS149S1100000_24.s0;
            if (AwemeRawAdExtensions.LIZIZ(aweme) != null && ((awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ.getAdSourceType() != 1)) {
                Integer numValueOf = null;
                C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("chat", AwemeRawAdExtensions.LIZIZ(aweme), "othershow", null);
                c19818112ZcLJ.LIZLLL("message_anchor", "refer");
                String groupIdForMob = aweme.getGroupIdForMob();
                String str2 = "";
                if (groupIdForMob == null) {
                    groupIdForMob = "";
                }
                c19818112ZcLJ.LIZJ(groupIdForMob, "group_id");
                String authorUid = aweme.getAuthorUid();
                if (authorUid == null) {
                    authorUid = "";
                }
                c19818112ZcLJ.LIZJ(authorUid, "author_id");
                AnchorInfo anchorInfo = aweme.getAnchorInfo();
                if (anchorInfo != null && (id = anchorInfo.getId()) != null) {
                    str2 = id;
                }
                c19818112ZcLJ.LIZJ(str2, "anchor_id");
                c19818112ZcLJ.LIZJ("consult", "anchor_type");
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ2 != null) {
                    numValueOf = Integer.valueOf(awemeRawAdLIZIZ2.getStock_type());
                }
                c19818112ZcLJ.LIZJ(numValueOf, "stock_type");
                c19818112ZcLJ.LIZJ(str, "enter_from");
                c19818112ZcLJ.LJIIIZ();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS149S1100000_24 aLambdaS149S1100000_24, Object obj) {
        String strLJJLIIIJLJLI;
        Integer numValueOf;
        String aid;
        LogPbBean logPb;
        List<Aweme> awemeList;
        Aweme aweme;
        List<Aweme> awemeList2;
        AlienCardFetchResponse alienCardFetchResponse = (AlienCardFetchResponse) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch card success: from:");
        sb.append(aLambdaS149S1100000_24.s0);
        sb.append(", businessId:");
        String imprId = null;
        if (alienCardFetchResponse != null) {
            strLJJLIIIJLJLI = alienCardFetchResponse.LJJLIIIJLJLI();
        } else {
            strLJJLIIIJLJLI = null;
        }
        sb.append(strLJJLIIIJLJLI);
        sb.append(", listSize:");
        if (alienCardFetchResponse != null && (awemeList2 = alienCardFetchResponse.getAwemeList()) != null) {
            numValueOf = Integer.valueOf(awemeList2.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", firstAid:");
        if (alienCardFetchResponse != null && (awemeList = alienCardFetchResponse.getAwemeList()) != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) awemeList)) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", logId:");
        if (alienCardFetchResponse != null && (logPb = alienCardFetchResponse.getLogPb()) != null) {
            imprId = logPb.getImprId();
        }
        sb.append(imprId);
        CrashlyticsWrapper.log(4, "AlienCardTemplateModel", StringBuilderCache.release(sb));
        InterfaceC1034670cvG interfaceC1034670cvG = (InterfaceC1034670cvG) aLambdaS149S1100000_24.l1;
        if (interfaceC1034670cvG != null) {
            interfaceC1034670cvG.LIZ(alienCardFetchResponse);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS149S1100000_24(String str, String str2, Function1<? super SharePackage, Unit> function1) {
        super(1);
        this.$t = function1;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS149S1100000_24(C1050030dK2 c1050030dK2, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1050030dK2;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS149S1100000_24(FriendFeedEmojiBar friendFeedEmojiBar, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = friendFeedEmojiBar;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS149S1100000_24(String str, InterfaceC1034670cvG interfaceC1034670cvG, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = interfaceC1034670cvG;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS149S1100000_24(Aweme aweme, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = aweme;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS149S1100000_24(C1041510d6I c1041510d6I, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1041510d6I;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS149S1100000_24(String str, ECSearchFragment eCSearchFragment, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = eCSearchFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS149S1100000_24(String str, Serializable serializable, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = serializable;
    }
}
