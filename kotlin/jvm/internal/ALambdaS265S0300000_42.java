package kotlin.jvm.internal;

import X.AbstractC20673315oG;
import X.C028M;
import X.C05DQ;
import X.C08LD;
import X.C0D8K;
import X.C0HZA;
import X.C1002310c54;
import X.C1015280cPz;
import X.C1082940eB7;
import X.C1094630eTy;
import X.C1094720eU7;
import X.C1280360jJX;
import X.C1318760kJT;
import X.C1354840lFf;
import X.C15F6;
import X.C15F7;
import X.C15MJ;
import X.C160Y;
import X.C16H1;
import X.C16HE;
import X.C16X3;
import X.C1909230zfq;
import X.C19870812i7;
import X.C20547915Lu;
import X.C20648215kD;
import X.C20673215oF;
import X.C20778616Cn;
import X.C411310Fxm;
import X.InterfaceC1094210eTI;
import X.InterfaceC207658167p;
import X.InterfaceC2238708j8;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.jedi.model.sync.SynckerImpl;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.model.poi.resp.CollectTextConfig;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.interfaces.DraweeController;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorBusinessType;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.feed.bottombar.provider.FeedBottomPoiSupplementProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.share.command.Command;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.location.permission.BottomBar;
import com.ss.android.ugc.aweme.newdetail.component.feed.ugc.PoiUgcFlowFeedView;
import com.ss.android.ugc.aweme.poi.bean.PoiAwemeAddPoiResp;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageInfo;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumStruct;
import com.ss.android.ugc.aweme.poi.photopage.model.PhotoData;
import com.ss.android.ugc.aweme.poi.photopage.model.RequestStatus;
import com.ss.android.ugc.aweme.poi.photopage.model.TabInfo;
import com.ss.android.ugc.aweme.poi.rate.ui.PoiSpuRateListFragment;
import com.ss.android.ugc.aweme.poi.rate.viewmodel.PoiSpuRateListState;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.share.LinkOutWrapChannel;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.fe.method.AwemeIdShareChannel;
import com.ss.android.ugc.aweme.share.improve.channel.PlayletQrCodeChannel;
import com.ss.android.ugc.aweme.share.improve.channel.UserQrCodeChannel;
import com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage;
import com.ss.android.ugc.aweme.share.improve.strategy.CommandShareChannel;
import com.ss.android.ugc.aweme.share.improve.strategy.GuideShareChannel;
import com.ss.android.ugc.aweme.share.utils.ShareCommandDialogHelper;
import com.ss.android.ugc.aweme.share.utils.ShareCommandManager;
import com.ss.android.ugc.aweme.share.utils.ShareHelper;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.shortvideo.ui.JxReeditAnchorPublishExtension;
import com.ss.android.ugc.aweme.utils.AnchorUpdater;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.views.DmtLoadingDialog;
import com.ss.android.ugc.awemepushapi.PushGuideGroups;
import com.ss.android.ugc.awemepushapi.PushGuideMessage;
import com.ss.android.ugc.awemepushapi.PushGuideSelection;
import com.ss.android.ugc.push.permission_dialog.optionalview.OptionalDialogFragment;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class ALambdaS265S0300000_42 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS265S0300000_42(InterfaceC1094210eTI interfaceC1094210eTI, User user, SharePackage sharePackage, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC1094210eTI;
        this.l2 = user;
        this.l1 = sharePackage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS265S0300000_42(InterfaceC1094210eTI interfaceC1094210eTI, SeriesStructV2 seriesStructV2, SharePackage sharePackage, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC1094210eTI;
        this.l1 = seriesStructV2;
        this.l2 = sharePackage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS265S0300000_42(C1094720eU7 c1094720eU7, Context context, C1094630eTy c1094630eTy, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1094720eU7;
        this.l1 = context;
        this.l2 = c1094630eTy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS265S0300000_42(C20547915Lu c20547915Lu, Activity activity, BottomBar bottomBar, int i) {
        super(1);
        this.$t = i;
        this.l1 = c20547915Lu;
        this.l0 = activity;
        this.l2 = bottomBar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS265S0300000_42(C15MJ c15mj, Activity activity, com.bytedance.locallife.poi.newdetail.component.BottomBar bottomBar, int i) {
        super(1);
        this.$t = i;
        this.l1 = c15mj;
        this.l0 = activity;
        this.l2 = bottomBar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS265S0300000_42(C20673215oF c20673215oF, LinkOutWrapChannel linkOutWrapChannel, Context context, int i) {
        super(1);
        this.$t = i;
        this.l0 = c20673215oF;
        this.l2 = linkOutWrapChannel;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS265S0300000_42(Activity activity, PoiUgcFlowFeedView poiUgcFlowFeedView, PoiUgcFeedItem poiUgcFeedItem, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l2 = poiUgcFlowFeedView;
        this.l1 = poiUgcFeedItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS265S0300000_42(SynckerImpl.SyncTransformer syncTransformer, SynckerImpl.SyncTransformer<K, V, K1, V1> syncTransformer2, K k, V v) {
        super(1);
        this.$t = v;
        this.l2 = syncTransformer;
        this.l0 = syncTransformer2;
        this.l1 = k;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS265S0300000_42(FeedBottomPoiSupplementProvider feedBottomPoiSupplementProvider, View view, VideoItemParams videoItemParams, int i) {
        super(1);
        this.$t = i;
        this.l2 = feedBottomPoiSupplementProvider;
        this.l0 = view;
        this.l1 = videoItemParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS265S0300000_42(Aweme aweme, Ref.IntRef intRef, PoiSpuRateListFragment poiSpuRateListFragment, int i) {
        super(1);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = intRef;
        this.l2 = poiSpuRateListFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS265S0300000_42(ExtensionMisc extensionMisc, JxReeditAnchorPublishExtension jxReeditAnchorPublishExtension, AnchorPublishStruct anchorPublishStruct, int i) {
        super(1);
        this.$t = i;
        this.l0 = extensionMisc;
        this.l2 = jxReeditAnchorPublishExtension;
        this.l1 = anchorPublishStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS265S0300000_42(Function1 function1, Function1<? super K, ? extends K1> function12, Function2<? super V1, ? super V, Boolean> function2, Function2<? super V1, ? super V, ? extends V1> function22) {
        super(1);
        this.$t = function22;
        this.l2 = function1;
        this.l0 = function12;
        this.l1 = function2;
    }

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
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS265S0300000_42 aLambdaS265S0300000_42, Object obj) {
        InterfaceC1094210eTI it = (InterfaceC1094210eTI) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new PlayletQrCodeChannel((InterfaceC1094210eTI) aLambdaS265S0300000_42.l0, (SeriesStructV2) aLambdaS265S0300000_42.l1, (SharePackage) aLambdaS265S0300000_42.l2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS265S0300000_42 aLambdaS265S0300000_42, Object obj) {
        InterfaceC1094210eTI it = (InterfaceC1094210eTI) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new UserQrCodeChannel((InterfaceC1094210eTI) aLambdaS265S0300000_42.l0, (User) aLambdaS265S0300000_42.l2, (SharePackage) aLambdaS265S0300000_42.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS265S0300000_42 aLambdaS265S0300000_42, Object obj) {
        C15F6 keySyncTo = (C15F6) obj;
        Intrinsics.checkNotNullParameter(keySyncTo, "$this$keySyncTo");
        Intrinsics.needClassReification();
        ALambdaS979S0100000_42 aLambdaS979S0100000_42 = new ALambdaS979S0100000_42((Function1) aLambdaS265S0300000_42.l2, 10);
        keySyncTo.getClass();
        keySyncTo.LIZIZ = aLambdaS979S0100000_42;
        Intrinsics.needClassReification();
        keySyncTo.LIZJ = new ALambdaS646S0200000_42((Function1) aLambdaS265S0300000_42.l1, (Function1) aLambdaS265S0300000_42.l0, 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS265S0300000_42 aLambdaS265S0300000_42, Object obj) {
        C15F6 keySyncTo = (C15F6) obj;
        Intrinsics.checkNotNullParameter(keySyncTo, "$this$keySyncTo");
        ALambdaS979S0100000_42 aLambdaS979S0100000_42 = new ALambdaS979S0100000_42((Function1) aLambdaS265S0300000_42.l2, 11);
        keySyncTo.getClass();
        keySyncTo.LIZIZ = aLambdaS979S0100000_42;
        keySyncTo.LIZJ = new ALambdaS646S0200000_42((Function2) aLambdaS265S0300000_42.l0, (Function2) aLambdaS265S0300000_42.l1, 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS265S0300000_42 aLambdaS265S0300000_42, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((LinkOutWrapChannel) aLambdaS265S0300000_42.l2).a.LIZIZ(new C20673215oF(it, ((C20673215oF) aLambdaS265S0300000_42.l0).LIZJ), (Context) aLambdaS265S0300000_42.l1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shareLink success, linkDesc: ");
        sb.append(it);
        CrashlyticsWrapper.log(4, "LinkOutWrapChannel", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS265S0300000_42 aLambdaS265S0300000_42, Object obj) {
        Aweme aweme = (Aweme) obj;
        if (aweme != null) {
            Context context = (Context) aLambdaS265S0300000_42.l1;
            AwemeIdShareChannel awemeIdShareChannel = (AwemeIdShareChannel) aLambdaS265S0300000_42.l2;
            AbstractC20673315oG abstractC20673315oG = (AbstractC20673315oG) aLambdaS265S0300000_42.l0;
            Set<Integer> set = AwemeSharePackage.b;
            new GuideShareChannel(awemeIdShareChannel.a, new C1082940eB7(aweme, AwemeSharePackage.Companion.LJIIIIZZ(aweme, C1280360jJX.LIZIZ(context), 0, "", "", null), new InterfaceC2238708j8() { // from class: X.085G
                @Override // X.InterfaceC2238708j8
                public final void onInternalEvent(C21629419e5 c21629419e5) {
                }
            }, null), "").LJI(context, abstractC20673315oG);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS265S0300000_42 aLambdaS265S0300000_42, Object obj) {
        Command command = (Command) obj;
        ShareCommandManager.LIZJ((C1094720eU7) aLambdaS265S0300000_42.l0, (Context) aLambdaS265S0300000_42.l1, command, (C1094630eTy) aLambdaS265S0300000_42.l2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("async get share command success, command: ");
        sb.append(command);
        CrashlyticsWrapper.log(4, "ShareCommandManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS265S0300000_42 aLambdaS265S0300000_42, Object obj) {
        Throwable th = (Throwable) obj;
        C20648215kD.LIZIZ(((C1094720eU7) aLambdaS265S0300000_42.l0).LJIILJJIL, "share_command_gen_command", null, 6);
        C1094630eTy c1094630eTy = (C1094630eTy) aLambdaS265S0300000_42.l2;
        if (c1094630eTy != null) {
            c1094630eTy.LIZ((C1094720eU7) aLambdaS265S0300000_42.l0, (Context) aLambdaS265S0300000_42.l1);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("async get share command error, throwable: ");
        sb.append(th);
        CrashlyticsWrapper.log(6, "ShareCommandManager", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS265S0300000_42 aLambdaS265S0300000_42, Object obj) {
        C0D8K cur = (C0D8K) obj;
        Intrinsics.checkNotNullParameter(cur, "cur");
        Object objLIZ = cur.LIZ();
        SynckerImpl.BatchSyncTransformer batchSyncTransformer = (SynckerImpl.BatchSyncTransformer) aLambdaS265S0300000_42.l2;
        Object obj2 = aLambdaS265S0300000_42.l1;
        Object obj3 = aLambdaS265S0300000_42.l0;
        Object objInvoke = ((C15F7) batchSyncTransformer.b).LIZJ.invoke(obj2, objLIZ);
        if (!(!Intrinsics.areEqual(objInvoke, objLIZ))) {
            objInvoke = null;
        }
        return TuplesKt.to(obj3, objInvoke);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS265S0300000_42 aLambdaS265S0300000_42, Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
        Object first = pair.getFirst();
        Object second = pair.getSecond();
        Object objInvoke = ((C15F6) ((SynckerImpl.SyncTransformer) aLambdaS265S0300000_42.l2).b).LIZJ.invoke(aLambdaS265S0300000_42.l0, aLambdaS265S0300000_42.l1, second);
        if (C19870812i7.LIZ(objInvoke, second)) {
            objInvoke = null;
        }
        return TuplesKt.to(first, objInvoke);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS265S0300000_42 aLambdaS265S0300000_42, Object obj) {
        TextView textView = (TextView) obj;
        Intrinsics.checkNotNullParameter(textView, "$this$null");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((C15MJ) aLambdaS265S0300000_42.l1).LIZ);
        sb.append(' ');
        sb.append(((C15MJ) aLambdaS265S0300000_42.l1).LIZIZ);
        textView.setText(StringBuilderCache.release(sb));
        C05DQ.LIZ(textView, ((C15MJ) aLambdaS265S0300000_42.l1).LIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Activity) aLambdaS265S0300000_42.l0, R.color.__res_0x7f060156), new ALambdaS515S0200000_42((com.bytedance.locallife.poi.newdetail.component.BottomBar) aLambdaS265S0300000_42.l2, (Activity) aLambdaS265S0300000_42.l0, 30), null, 18);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS265S0300000_42 aLambdaS265S0300000_42, Object obj) {
        TextView textView = (TextView) obj;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((C20547915Lu) aLambdaS265S0300000_42.l1).LIZ);
        sb.append(' ');
        sb.append(((C20547915Lu) aLambdaS265S0300000_42.l1).LIZIZ);
        textView.setText(StringBuilderCache.release(sb));
        C05DQ.LIZ(textView, ((C20547915Lu) aLambdaS265S0300000_42.l1).LIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2((Activity) aLambdaS265S0300000_42.l0, R.color.__res_0x7f060156), new ALambdaS515S0200000_42((BottomBar) aLambdaS265S0300000_42.l2, (Activity) aLambdaS265S0300000_42.l0, 63), null, 18);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS265S0300000_42 aLambdaS265S0300000_42, Object obj) {
        RecyclerView.LayoutManager layoutManager;
        View viewFindViewByPosition;
        String aid;
        Aweme awemeLIZ;
        PoiSpuRateListState it = (PoiSpuRateListState) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Iterator<C20778616Cn> it2 = it.getListState().getList().iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            C20778616Cn next = it2.next();
            Aweme aweme = (Aweme) aLambdaS265S0300000_42.l0;
            String aid2 = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            C411310Fxm c411310Fxm = next.LIZ;
            if (c411310Fxm != null && (awemeLIZ = c411310Fxm.LIZ()) != null) {
                aid2 = awemeLIZ.getAid();
            }
            if (TextUtils.equals(aid, aid2)) {
                ((Ref.IntRef) aLambdaS265S0300000_42.l1).element = it.getListState().getList().indexOf(next);
                break;
            }
        }
        int i = ((Ref.IntRef) aLambdaS265S0300000_42.l1).element;
        if (i >= 0 && i < it.getListState().getList().size() && (layoutManager = ((RecyclerView) ((PoiSpuRateListFragment) aLambdaS265S0300000_42.l2)._$_findCachedViewById(R.id.trt)).getLayoutManager()) != null && (viewFindViewByPosition = layoutManager.findViewByPosition(((Ref.IntRef) aLambdaS265S0300000_42.l1).element)) != null) {
            ((RecyclerView) ((PoiSpuRateListFragment) aLambdaS265S0300000_42.l2)._$_findCachedViewById(R.id.trt)).scrollBy(0, (int) viewFindViewByPosition.getY());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS265S0300000_42 aLambdaS265S0300000_42, Object obj) {
        String shareWeiboDesc = ((ShareInfo) aLambdaS265S0300000_42.l1).getShareWeiboDesc();
        String strLJJIJIIJIL = ShareProxyService.extService().LJJIJIIJIL((ShareInfo) aLambdaS265S0300000_42.l1, ((CommandShareChannel) aLambdaS265S0300000_42.l2).a.key());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(shareWeiboDesc);
        sb.append(strLJJIJIIJIL);
        String string = ((Context) aLambdaS265S0300000_42.l0).getString(R.string.__res_0x7f118043);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{((Command) obj).getCommand()}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        ShareProxyService.extService().LJJIII((Context) aLambdaS265S0300000_42.l0, strRelease, null);
        ShareCommandDialogHelper shareCommandDialogHelper = ShareCommandDialogHelper.LIZ;
        Context context = (Context) aLambdaS265S0300000_42.l0;
        String strKey = ((CommandShareChannel) aLambdaS265S0300000_42.l2).a.key();
        String strLIZ = ShareHelper.LIZJ(((CommandShareChannel) aLambdaS265S0300000_42.l2).a.key(), ShareHelper.LIZLLL()).LIZ();
        if (strLIZ == null) {
            strLIZ = "";
        }
        shareCommandDialogHelper.getClass();
        ShareCommandDialogHelper.LIZJ(context, strKey, strLIZ, strRelease, R.string.__res_0x7f118035, R.string.__res_0x7f118034, null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS265S0300000_42 aLambdaS265S0300000_42, Object obj) {
        AnchorTransData anchorTransData;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        AnchorUpdater updateAnchor = ((ExtensionMisc) aLambdaS265S0300000_42.l0).getExtensionDataRepo().getUpdateAnchor();
        if (zBooleanValue) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), "已成功添加抖音精选标签", null, null, 0, true, null, false, 220, null);
            C08LD c08ldLIZIZ = ((JxReeditAnchorPublishExtension) aLambdaS265S0300000_42.l2).LIZIZ();
            c08ldLIZIZ.d.setVisibility(8);
            c08ldLIZIZ.e.setVisibility(0);
            int type = AnchorBusinessType.JINGXUAN_ANCHOR.getTYPE();
            String strLIZLLL = ((AnchorPublishStruct) aLambdaS265S0300000_42.l1).LIZLLL();
            if (strLIZLLL == null) {
                strLIZLLL = "";
            }
            String title = ((AnchorPublishStruct) aLambdaS265S0300000_42.l1).getTitle();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(AccountProxyService.userService().getCurUserId());
            sb.append(System.currentTimeMillis());
            anchorTransData = new AnchorTransData("inner_auto_add", type, strLIZLLL, title, "", 29, StringBuilderCache.release(sb), null, null);
        } else {
            anchorTransData = null;
        }
        updateAnchor.setValue(anchorTransData);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS265S0300000_42 aLambdaS265S0300000_42, Object obj) {
        List<PushGuideSelection> selections;
        PushGuideSelection pushGuideSelection;
        List<PushGuideGroups> pushGroups;
        PushGuideGroups pushGuideGroups;
        int iIntValue = ((Number) obj).intValue();
        PushGuideMessage pushGuideMessage = ((OptionalDialogFragment) aLambdaS265S0300000_42.l2).pushGuideMessage;
        if (pushGuideMessage != null && (selections = pushGuideMessage.getSelections()) != null && (pushGuideSelection = selections.get(iIntValue)) != null && (pushGroups = pushGuideSelection.getPushGroups()) != null && (pushGuideGroups = pushGroups.get(0)) != null) {
            OptionalDialogFragment optionalDialogFragment = (OptionalDialogFragment) aLambdaS265S0300000_42.l2;
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS265S0300000_42.l1;
            Ref.ObjectRef objectRef2 = (Ref.ObjectRef) aLambdaS265S0300000_42.l0;
            DmtTextView dmtTextView = optionalDialogFragment.mPushTitle;
            RemoteImageView remoteImageView = null;
            if (dmtTextView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPushTitle");
                dmtTextView = null;
            }
            dmtTextView.setText(pushGuideGroups.getPushTitle());
            DmtTextView dmtTextView2 = optionalDialogFragment.mPushContent;
            if (dmtTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPushContent");
                dmtTextView2 = null;
            }
            dmtTextView2.setText(pushGuideGroups.getPushContent());
            if (optionalDialogFragment.getContext() != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[initData]mPushAvatar url:");
                sb.append(pushGuideGroups.getAvatarUrl());
                C0HZA.LJI("OptionalDialogFragment", StringBuilderCache.release(sb));
                if (TextUtils.equals(pushGuideGroups.getAvatarUrl(), (CharSequence) objectRef.element)) {
                    C0HZA.LJI("OptionalDialogFragment", "[initData]set avatar controller");
                    RemoteImageView remoteImageView2 = optionalDialogFragment.mPushAvatar;
                    if (remoteImageView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mPushAvatar");
                    } else {
                        remoteImageView = remoteImageView2;
                    }
                    remoteImageView.setController((DraweeController) objectRef2.element);
                } else {
                    C0HZA.LJI("OptionalDialogFragment", "[initData]set avatar image url");
                    RemoteImageView remoteImageView3 = optionalDialogFragment.mPushAvatar;
                    if (remoteImageView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mPushAvatar");
                    } else {
                        remoteImageView = remoteImageView3;
                    }
                    remoteImageView.setImageURI(pushGuideGroups.getAvatarUrl());
                }
            }
        }
        ((OptionalDialogFragment) aLambdaS265S0300000_42.l2).setSelectionType();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS265S0300000_42 aLambdaS265S0300000_42, Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Object objCreateFailure;
        CollectTextConfig collectTextConfig;
        String schema;
        String strLIZIZ;
        String str6;
        String str7;
        DuxPopupNotice duxPopupNotice = (DuxPopupNotice) obj;
        Object obj2 = "";
        Intrinsics.checkNotNullParameter(duxPopupNotice, "$this$null");
        C1909230zfq c1909230zfq = new C1909230zfq();
        c1909230zfq.LJ("enter_from", "screenshot_tab");
        PoiBundle poiBundle = (PoiBundle) aLambdaS265S0300000_42.l1;
        String str8 = null;
        if (poiBundle != null) {
            str = poiBundle.poiId;
        } else {
            str = null;
        }
        c1909230zfq.LJ("poi_id", str);
        PoiBundle poiBundle2 = (PoiBundle) aLambdaS265S0300000_42.l1;
        if (poiBundle2 != null) {
            str2 = poiBundle2.backendType;
        } else {
            str2 = null;
        }
        c1909230zfq.LJ("poi_backend_type", str2);
        InterfaceC207658167p interfaceC207658167pLJIILL = HostServiceUtilsKt.LJIILL();
        PoiBundle poiBundle3 = (PoiBundle) aLambdaS265S0300000_42.l1;
        if (poiBundle3 != null) {
            str3 = poiBundle3.cityCode;
        } else {
            str3 = null;
        }
        if (interfaceC207658167pLJIILL.LIZ(str3)) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        c1909230zfq.LJ("poi_device_samecity", str4);
        PoiBundle poiBundle4 = (PoiBundle) aLambdaS265S0300000_42.l1;
        if (poiBundle4 != null) {
            str5 = poiBundle4.enterId;
        } else {
            str5 = null;
        }
        c1909230zfq.LJ("poi_enter_id", str5);
        PoiBundle poiBundle5 = (PoiBundle) aLambdaS265S0300000_42.l1;
        if (poiBundle5 != null) {
            str8 = poiBundle5.from;
        }
        c1909230zfq.LJ("poi_enter_page", str8);
        Map<String, String> map = c1909230zfq.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "newBuilder()\n           …               .builder()");
        C1015280cPz.LIZJ("click_favourite_hint", map);
        PoiBundle poiBundle6 = (PoiBundle) aLambdaS265S0300000_42.l1;
        try {
            JSONObject jSONObject = new JSONObject();
            if (poiBundle6 == null || (str6 = poiBundle6.enterId) == null) {
                str6 = "";
            }
            jSONObject.put("poi_enter_id", str6);
            if (poiBundle6 == null || (str7 = poiBundle6.from) == null) {
                str7 = "";
            }
            jSONObject.put("poi_enter_page", str7);
            objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.p.poi.scr.mo.PoiScreenshotCollectChannel$showNoticePopup$1$1$5", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj2 = objCreateFailure;
        }
        Intrinsics.checkNotNullExpressionValue(obj2, "runCatching {\n          …       }.getOrDefault(\"\")");
        String str9 = (String) obj2;
        PoiDetail poiDetail = ((C160Y) aLambdaS265S0300000_42.l2).LIZ.LIZJ;
        if (poiDetail != null && (collectTextConfig = poiDetail.collectTextConfig) != null && (schema = collectTextConfig.getSchema()) != null) {
            List<String> list = C028M.LIZ;
            String strLIZIZ2 = C028M.LIZIZ(schema, "enter_from", "screenshot_tab");
            if (strLIZIZ2 != null && (strLIZIZ = C028M.LIZIZ(strLIZIZ2, "mob_params", str9)) != null) {
                HostServiceUtilsKt.LJJJJI().LJFF((FragmentActivity) aLambdaS265S0300000_42.l0, strLIZIZ).LIZ();
            }
        }
        duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS265S0300000_42 aLambdaS265S0300000_42, Object obj) {
        int iIntValue;
        AlbumStruct albumStruct = (AlbumStruct) obj;
        if (albumStruct.LJJZZIII() == null && albumStruct.LJJLIIIJLJLI() == null) {
            ((C16H1) aLambdaS265S0300000_42.l2).s.setValue(RequestStatus.FAIL);
        } else {
            AlbumPageInfo albumPageInfoLJJLIIIJLJLI = albumStruct.LJJLIIIJLJLI();
            if (albumPageInfoLJJLIIIJLJLI != null) {
                HashMap map = (HashMap) aLambdaS265S0300000_42.l0;
                C16H1 c16h1 = (C16H1) aLambdaS265S0300000_42.l2;
                String tabId = albumPageInfoLJJLIIIJLJLI.getTabId();
                if (tabId != null) {
                    map.put(tabId, albumStruct.LJJLIIIJLJLI());
                    c16h1.u.put(tabId, RequestStatus.SUCCESS);
                    c16h1.f4273t.setValue(tabId);
                    AlbumPageInfo albumPageInfo = (AlbumPageInfo) map.get(tabId);
                    if (albumPageInfo != null) {
                        albumPageInfo.setHasMore(albumPageInfoLJJLIIIJLJLI.getHasMore());
                    }
                    AlbumPageInfo albumPageInfo2 = (AlbumPageInfo) map.get(tabId);
                    if (albumPageInfo2 != null) {
                        albumPageInfo2.setNextOffset(albumPageInfoLJJLIIIJLJLI.getNextOffset());
                    }
                }
                List<PhotoData> photoData = albumPageInfoLJJLIIIJLJLI.getPhotoData();
                if (photoData != null && photoData.size() > 0 && photoData.get(0).getMediaType() == 1) {
                    c16h1.h = true;
                }
            }
            ((MutableLiveData) aLambdaS265S0300000_42.l1).setValue(albumStruct.LJJZZIII());
            ((C16H1) aLambdaS265S0300000_42.l2).H.setValue(new C16HE(albumStruct.LJJLIIJ(), albumStruct.LJJLIIIJLLLLLLLZ()));
            ((C16H1) aLambdaS265S0300000_42.l2).I.setValue(Boolean.valueOf(albumStruct.LJJLL()));
        }
        C16H1 c16h12 = (C16H1) aLambdaS265S0300000_42.l2;
        Integer numLJJZ = albumStruct.LJJZ();
        if (numLJJZ != null) {
            iIntValue = numLJJZ.intValue();
        } else {
            iIntValue = 5;
        }
        c16h12.b = iIntValue;
        ((C16H1) aLambdaS265S0300000_42.l2).B = albumStruct.LJJZZI();
        ((C16H1) aLambdaS265S0300000_42.l2).F = albumStruct.LJJLJLI();
        ((C16H1) aLambdaS265S0300000_42.l2).G = albumStruct.LJJLJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS265S0300000_42 aLambdaS265S0300000_42, Object obj) {
        Map<String, Object> mapLIZJ;
        String str;
        String aid;
        PoiAwemeAddPoiResp poiAwemeAddPoiResp = (PoiAwemeAddPoiResp) obj;
        FeedBottomPoiSupplementProvider feedBottomPoiSupplementProvider = (FeedBottomPoiSupplementProvider) aLambdaS265S0300000_42.l2;
        DmtLoadingDialog dmtLoadingDialog = feedBottomPoiSupplementProvider.s;
        String str2 = null;
        if (dmtLoadingDialog != null) {
            dmtLoadingDialog.dismiss();
            feedBottomPoiSupplementProvider.s = null;
        }
        if (poiAwemeAddPoiResp.LJJLIIIJLJLI() != null && Intrinsics.areEqual(poiAwemeAddPoiResp.LJJLIIIJLJLI(), Boolean.TRUE)) {
            DuxToast.showSuccessToast(((View) aLambdaS265S0300000_42.l0).getContext(), ((View) aLambdaS265S0300000_42.l0).getContext().getString(R.string.__res_0x7f111bb5));
            C16X3 c16x3 = ((FeedBottomPoiSupplementProvider) aLambdaS265S0300000_42.l2).o;
            if (c16x3 != null && (mapLIZJ = c16x3.LIZJ()) != null) {
                Object obj2 = mapLIZJ.get("poi_name");
                if (obj2 instanceof String) {
                    str = (String) obj2;
                } else {
                    str = null;
                }
                if (AwemeRawAdExtensions.LJIIZILJ(str)) {
                    FeedBottomPoiSupplementProvider feedBottomPoiSupplementProvider2 = (FeedBottomPoiSupplementProvider) aLambdaS265S0300000_42.l2;
                    VideoItemParams videoItemParams = (VideoItemParams) aLambdaS265S0300000_42.l1;
                    PoiStruct poiStruct = (PoiStruct) GsonUtil.fromJson(GsonUtil.toJson(mapLIZJ), PoiStruct.class);
                    Aweme aweme = feedBottomPoiSupplementProvider2.g;
                    if (aweme != null) {
                        aweme.setPoiStruct(poiStruct);
                    }
                    if (feedBottomPoiSupplementProvider2.i != null) {
                        C1318760kJT c1318760kJT = feedBottomPoiSupplementProvider2.j;
                        if (c1318760kJT == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mDataCenter");
                            c1318760kJT = null;
                        }
                        c1318760kJT.bl1(new C1354840lFf(feedBottomPoiSupplementProvider2.g, videoItemParams.getEventType(), videoItemParams.LJJIJIIJIL()), "update_feeds_anchor");
                    }
                    feedBottomPoiSupplementProvider2.LJJIIZ();
                    if (poiStruct != null) {
                        str2 = poiStruct.poiId;
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
                    eventMapBuilderNewBuilder.appendParam("enter_method", "click_add_poi_bar");
                    String str3 = "";
                    if (str2 == null) {
                        str2 = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("poi_id", str2);
                    Aweme aweme2 = feedBottomPoiSupplementProvider2.g;
                    if (aweme2 != null && (aid = aweme2.getAid()) != null) {
                        str3 = aid;
                    }
                    eventMapBuilderNewBuilder.appendParam("group_id", str3);
                    Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                    C1002310c54.LIZJ("additional_poi_success", mapBuilder);
                }
            }
        } else {
            String string = ((View) aLambdaS265S0300000_42.l0).getContext().getString(R.string.__res_0x7f111bb4);
            int i = poiAwemeAddPoiResp.status_code;
            if (i != 4 && i != 5 && AwemeRawAdExtensions.LJIIZILJ(poiAwemeAddPoiResp.status_msg)) {
                string = poiAwemeAddPoiResp.status_msg;
            }
            DmtToast.makeNeutralToast(((View) aLambdaS265S0300000_42.l0).getContext(), string).show();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$8(kotlin.jvm.internal.ALambdaS265S0300000_42 r13, java.lang.Object r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS265S0300000_42.invoke$8(kotlin.jvm.internal.ALambdaS265S0300000_42, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS265S0300000_42(SynckerImpl.BatchSyncTransformer batchSyncTransformer, SynckerImpl.BatchSyncTransformer<V, K1, V1> batchSyncTransformer2, V1 v1, K1 k1) {
        super(1);
        this.$t = k1;
        this.l2 = batchSyncTransformer;
        this.l1 = batchSyncTransformer2;
        this.l0 = v1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS265S0300000_42(OptionalDialogFragment optionalDialogFragment, OptionalDialogFragment optionalDialogFragment2, Ref.ObjectRef<String> objectRef, Ref.ObjectRef<AbstractDraweeController<?, ?>> objectRef2) {
        super(1);
        this.$t = objectRef2;
        this.l2 = optionalDialogFragment;
        this.l1 = optionalDialogFragment2;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS265S0300000_42(Function1 function1, Function1<? super K, ? extends K1> function12, Function1<? super K, Boolean> function13, Function1<? super List<? extends V>, ? extends List<? extends V1>> function14) {
        super(1);
        this.$t = function14;
        this.l2 = function1;
        this.l1 = function12;
        this.l0 = function13;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS265S0300000_42(C16H1 c16h1, C16H1 c16h12, MutableLiveData<List<TabInfo>> mutableLiveData, HashMap<String, AlbumPageInfo> map) {
        super(1);
        this.$t = map;
        this.l2 = c16h1;
        this.l1 = c16h12;
        this.l0 = mutableLiveData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS265S0300000_42(ShareInfo shareInfo, CommandShareChannel commandShareChannel, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = shareInfo;
        this.l2 = commandShareChannel;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS265S0300000_42(PoiBundle poiBundle, C160Y c160y, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.l1 = poiBundle;
        this.l2 = c160y;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS265S0300000_42(Context context, AwemeIdShareChannel awemeIdShareChannel, AbstractC20673315oG abstractC20673315oG, int i) {
        super(1);
        this.$t = i;
        this.l1 = context;
        this.l2 = awemeIdShareChannel;
        this.l0 = abstractC20673315oG;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS265S0300000_42(C1094720eU7 c1094720eU7, C1094630eTy c1094630eTy, Context context, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1094720eU7;
        this.l2 = c1094630eTy;
        this.l1 = context;
    }
}
