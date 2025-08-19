package kotlin.jvm.internal;

import X.C086D;
import X.C094F;
import X.C09CT;
import X.C09CW;
import X.C0H2Z;
import X.C1BMS;
import X.C20995084g;
import X.C2203208dP;
import X.C2203408dR;
import X.C2203708dU;
import X.C2264931DeC;
import X.C2372909Bk;
import X.C2374309By;
import X.C2375609Cl;
import X.C548730LXg;
import Y.AComparatorS9S0010000_4;
import Y.AConsumerS92S0100000_4;
import android.content.ContentValues;
import android.content.DialogInterface;
import android.database.sqlite.SQLiteDatabase;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.DialogMethod;
import com.bytedance.android.ug.legacy.api.desktopguide.SceneStrategyData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.small.SmallEmoticonHolder;
import com.ss.android.ugc.aweme.enterprise.downloadlist.CertificateTaskViewModel;
import com.ss.android.ugc.aweme.enterprise.downloadlist.model.CertificateTaskStruct;
import com.ss.android.ugc.aweme.feed.avatar_entrance.FeedAvatarEntranceIdentify;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.activity.LandscapePanelPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.playlet.center.widget.PlayletCenterAppWidgetGuideHolder;
import com.ss.android.ugc.aweme.playlet.center.widget.PlayletPageAppWidgetGuideHolder;
import com.ss.android.ugc.aweme.profile.ui.CardEntryEditActivity;
import com.ss.android.ugc.aweme.projectscreen_api.api.ICastService;
import com.ss.android.ugc.aweme.projectscreen_api.experiment.CastLongVideoAutoPlayOptExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* loaded from: classes45.dex */
public class ALambdaS582S0200000_4 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS582S0200000_4(C548730LXg c548730LXg, Aweme aweme, int i) {
        super(2);
        this.$t = i;
        this.l1 = c548730LXg;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS582S0200000_4(VideoItemParams videoItemParams, C1BMS c1bms, int i) {
        super(2);
        this.$t = i;
        this.l0 = videoItemParams;
        this.l1 = c1bms;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS582S0200000_4(PlayletCenterAppWidgetGuideHolder playletCenterAppWidgetGuideHolder, PlayletCenterAppWidgetGuideHolder playletCenterAppWidgetGuideHolder2, Function1<? super Boolean, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l1 = playletCenterAppWidgetGuideHolder;
        this.l0 = playletCenterAppWidgetGuideHolder2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS582S0200000_4(CardEntryEditActivity cardEntryEditActivity, CardEntryEditActivity cardEntryEditActivity2, Function0<Unit> function0) {
        super(2);
        this.$t = function0;
        this.l1 = cardEntryEditActivity;
        this.l0 = cardEntryEditActivity2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS582S0200000_4 aLambdaS582S0200000_4, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        ((Ref.IntRef) aLambdaS582S0200000_4.l1).element = iIntValue;
        ((Ref.IntRef) aLambdaS582S0200000_4.l0).element = iIntValue2;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS582S0200000_4(LandscapePanelPresenter landscapePanelPresenter, Ref.BooleanRef booleanRef, int i) {
        super(2);
        this.$t = i;
        this.l1 = landscapePanelPresenter;
        this.l0 = booleanRef;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS582S0200000_4 aLambdaS582S0200000_4, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((DialogMethod) aLambdaS582S0200000_4.l1).finishWithResult(new C20995084g(1, "right"));
        ((Function0) ((Ref.ObjectRef) aLambdaS582S0200000_4.l0).element).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS582S0200000_4 aLambdaS582S0200000_4, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((DialogMethod) aLambdaS582S0200000_4.l1).finishWithResult(new C20995084g(1, "left"));
        ((Function0) ((Ref.ObjectRef) aLambdaS582S0200000_4.l0).element).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS582S0200000_4 aLambdaS582S0200000_4, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        FeedAvatarEntranceIdentify feedAvatarEntranceIdentifyLJFF = ((VideoItemParams) aLambdaS582S0200000_4.l0).LJFF();
        if (feedAvatarEntranceIdentifyLJFF != null) {
            VideoItemParams videoItemParams = (VideoItemParams) aLambdaS582S0200000_4.l0;
            Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
            Task.callInBackground(new C086D(feedAvatarEntranceIdentifyLJFF, videoItemParams, false));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss((C1BMS) aLambdaS582S0200000_4.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS582S0200000_4 aLambdaS582S0200000_4, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = ((PlayletCenterAppWidgetGuideHolder) aLambdaS582S0200000_4.l1).LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check: ");
        sb.append(zBooleanValue);
        sb.append(' ');
        sb.append((SceneStrategyData) obj2);
        ALog.i(str, StringBuilderCache.release(sb));
        ((Function1) aLambdaS582S0200000_4.l0).invoke(Boolean.valueOf(zBooleanValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS582S0200000_4 aLambdaS582S0200000_4, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((PlayletPageAppWidgetGuideHolder) aLambdaS582S0200000_4.l1).getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check: ");
        sb.append(zBooleanValue);
        sb.append(' ');
        sb.append((SceneStrategyData) obj2);
        ALog.i("PlayletPageAppWidgetGuideHolder", StringBuilderCache.release(sb));
        ((Function1) aLambdaS582S0200000_4.l0).invoke(Boolean.valueOf(zBooleanValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS582S0200000_4 aLambdaS582S0200000_4, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((Function0) aLambdaS582S0200000_4.l0).invoke();
        TrackerAttributionWrapper.mobClickHelperOnEventV3("cancel_save_expand_service_edit", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.profile.util.CardEntriesMob", "com.ss.android.ugc.aweme.profile.util.CardEntriesMob", "mobServiceCancelSaveEdit", "()V", "0");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS582S0200000_4(CertificateTaskViewModel certificateTaskViewModel, CertificateTaskStruct certificateTaskStruct, int i) {
        super(2);
        this.$t = i;
        this.l1 = certificateTaskViewModel;
        this.l0 = certificateTaskStruct;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS582S0200000_4 aLambdaS582S0200000_4, Object obj, Object obj2) {
        View view = (View) obj;
        DialogFragment dialog = (DialogFragment) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        C2375609Cl c2375609Cl = (C2375609Cl) ((C548730LXg) aLambdaS582S0200000_4.l1).b.getValue();
        if (c2375609Cl != null) {
            c2375609Cl.b.setValue(new C2203708dU<>((Aweme) aLambdaS582S0200000_4.l0, 1));
        }
        C2203208dP.LIZ(view, C2203208dP.LIZJ(new ALambdaS888S0100000_4((Aweme) aLambdaS582S0200000_4.l0, 730)));
        C2203408dR.LIZ(view);
        dialog.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS582S0200000_4 aLambdaS582S0200000_4, Object obj, Object obj2) {
        ViewGroup.LayoutParams layoutParams;
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        SmallEmoticonHolder smallEmoticonHolder = (SmallEmoticonHolder) aLambdaS582S0200000_4.l1;
        RemoteImageView remoteImageView = (RemoteImageView) aLambdaS582S0200000_4.l0;
        smallEmoticonHolder.getClass();
        if (iIntValue > 0 && iIntValue2 > 0) {
            int iDp2px = remoteImageView.getLayoutParams().height;
            if (iDp2px <= 0) {
                iDp2px = UnitUtils.dp2px(remoteImageView.getContext(), 30.0d);
            }
            int i = (int) (iDp2px * ((iIntValue * 1.0d) / iIntValue2));
            if (remoteImageView.getLayoutParams().width != i && (layoutParams = remoteImageView.getLayoutParams()) != null) {
                layoutParams.width = i;
                layoutParams.height = iDp2px;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteImageView, layoutParams);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS582S0200000_4(SmallEmoticonHolder smallEmoticonHolder, RemoteImageView remoteImageView, int i) {
        super(2);
        this.$t = i;
        this.l1 = smallEmoticonHolder;
        this.l0 = remoteImageView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS582S0200000_4 aLambdaS582S0200000_4, Object obj, Object obj2) {
        Long l = (Long) obj;
        Integer num = (Integer) obj2;
        ((CertificateTaskViewModel) aLambdaS582S0200000_4.l1).g.postValue(C09CW.LIZ);
        ((CertificateTaskStruct) aLambdaS582S0200000_4.l0).setStatus(5);
        ((CertificateTaskViewModel) aLambdaS582S0200000_4.l1).e.postValue("");
        C0H2Z dbHelper = ((CertificateTaskViewModel) aLambdaS582S0200000_4.l1).c;
        CertificateTaskStruct certificateTaskInfo = (CertificateTaskStruct) aLambdaS582S0200000_4.l0;
        Intrinsics.checkNotNullParameter(dbHelper, "dbHelper");
        Intrinsics.checkNotNullParameter(certificateTaskInfo, "certificateTaskInfo");
        SQLiteDatabase writableDatabase = dbHelper.getWritableDatabase();
        try {
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("downloadId", certificateTaskInfo.getDownloadId());
                contentValues.put("status", Integer.valueOf(certificateTaskInfo.getStatus()));
                contentValues.put("fileName", certificateTaskInfo.getFileName());
                contentValues.put("fileUrl", certificateTaskInfo.getFileUrl());
                contentValues.put("pollTime", Long.valueOf(certificateTaskInfo.getPollTime()));
                if (writableDatabase.query("CertificateDatabase", null, "downloadId = ?", new String[]{certificateTaskInfo.getDownloadId()}, null, null, null, null) != null) {
                    writableDatabase.delete("CertificateDatabase", "downloadId = ?", new String[]{certificateTaskInfo.getDownloadId()});
                }
                writableDatabase.insert("CertificateDatabase", null, contentValues);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.dow6.da.cer2", "inscer1tai", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            writableDatabase.close();
            C2374309By.LIZ((CertificateTaskStruct) aLambdaS582S0200000_4.l0, ((CertificateTaskViewModel) aLambdaS582S0200000_4.l1).j, l, num, 0);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            writableDatabase.close();
            throw th;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS582S0200000_4 aLambdaS582S0200000_4, Object obj, Object obj2) {
        CertificateTaskViewModel certificateTaskViewModel = (CertificateTaskViewModel) aLambdaS582S0200000_4.l1;
        certificateTaskViewModel.g.postValue(C09CT.LIZ);
        ((CertificateTaskViewModel) aLambdaS582S0200000_4.l1).f.postValue("");
        ((CertificateTaskViewModel) aLambdaS582S0200000_4.l1).Yk1((CertificateTaskStruct) aLambdaS582S0200000_4.l0);
        ((CertificateTaskViewModel) aLambdaS582S0200000_4.l1).e.postValue("");
        ((CertificateTaskViewModel) aLambdaS582S0200000_4.l1).getCompositeDisposable().add(((CertificateTaskViewModel) aLambdaS582S0200000_4.l1).al1().deleteCertificateTaskInfo(((CertificateTaskStruct) aLambdaS582S0200000_4.l0).getDownloadId()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS92S0100000_4((Function1) new ALambdaS477S0200000_4((CertificateTaskViewModel) aLambdaS582S0200000_4.l1, (CertificateTaskStruct) aLambdaS582S0200000_4.l0, 21), 14), new AConsumerS92S0100000_4((Function1) AFLambdaS356S0000000_4.get$arr$(262), 14)));
        C2374309By.LIZ((CertificateTaskStruct) aLambdaS582S0200000_4.l0, ((CertificateTaskViewModel) aLambdaS582S0200000_4.l1).j, (Long) obj, (Integer) obj2, 1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS582S0200000_4 aLambdaS582S0200000_4, Object obj, Object obj2) {
        String aid;
        C2264931DeC c2264931DeCLJIIJJI;
        C2264931DeC c2264931DeCLJIJJ;
        Aweme aweme;
        Aweme item = (Aweme) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(item, "item");
        LandscapeFeedItem landscapeFeedItem = ((LandscapePanelPresenter) aLambdaS582S0200000_4.l1).V().A;
        if (landscapeFeedItem != null) {
            if (!((Ref.BooleanRef) aLambdaS582S0200000_4.l0).element) {
                LandscapePanelPresenter landscapePanelPresenter = (LandscapePanelPresenter) aLambdaS582S0200000_4.l1;
                ((ArrayList) landscapePanelPresenter.p).addAll(landscapePanelPresenter.V().jl1().getList());
                LandscapePanelPresenter landscapePanelPresenter2 = (LandscapePanelPresenter) aLambdaS582S0200000_4.l1;
                landscapePanelPresenter2.q = landscapePanelPresenter2.V().z4;
                ((Ref.BooleanRef) aLambdaS582S0200000_4.l0).element = true;
            }
            if (CastLongVideoAutoPlayOptExperiment.LIZ()) {
                LandscapePanelPresenter landscapePanelPresenter3 = (LandscapePanelPresenter) aLambdaS582S0200000_4.l1;
                ICastService iCastService = landscapePanelPresenter3.j;
                LandscapeFeedItem landscapeFeedItem2 = landscapePanelPresenter3.V().A;
                if (landscapeFeedItem2 != null && (aweme = landscapeFeedItem2.getAweme()) != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (iCastService.LJIIL(aid)) {
                    C094F c094f = ((LandscapePanelPresenter) aLambdaS582S0200000_4.l1).k;
                    if (c094f != null && (c2264931DeCLJIJJ = c094f.LJIJJ()) != null) {
                        c2264931DeCLJIJJ.setValue(Boolean.TRUE);
                    }
                    C094F c094f2 = ((LandscapePanelPresenter) aLambdaS582S0200000_4.l1).k;
                    if (c094f2 != null && (c2264931DeCLJIIJJI = c094f2.LJIIJJI()) != null) {
                        c2264931DeCLJIIJJI.setValue(Boolean.TRUE);
                    }
                }
            }
            final LandscapeFeedItem landscapeFeedItem3 = new LandscapeFeedItem();
            landscapeFeedItem3.setAweme(item);
            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(CollectionsKt__CollectionsKt.listOf((Object[]) new LandscapeFeedItem[]{landscapeFeedItem3, landscapeFeedItem}), new AComparatorS9S0010000_4(zBooleanValue, 1));
            final int iIndexOf = listSortedWith.indexOf(landscapeFeedItem3);
            C2372909Bk c2372909BkJl1 = ((LandscapePanelPresenter) aLambdaS582S0200000_4.l1).V().jl1();
            final LandscapePanelPresenter landscapePanelPresenter4 = (LandscapePanelPresenter) aLambdaS582S0200000_4.l1;
            Runnable runnable = new Runnable() { // from class: X.08zz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    landscapePanelPresenter4.V().Jl1(landscapeFeedItem3);
                    landscapePanelPresenter4.V().p.setValue(TuplesKt.to(Integer.valueOf(iIndexOf), null));
                }
            };
            c2372909BkJl1.getClass();
            c2372909BkJl1.LJJI(listSortedWith, runnable);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS582S0200000_4(Ref.IntRef intRef, Ref.IntRef intRef2, int i) {
        super(2);
        this.$t = i;
        this.l1 = intRef;
        this.l0 = intRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS582S0200000_4(DialogMethod dialogMethod, DialogMethod dialogMethod2, Ref.ObjectRef<Function0<Unit>> objectRef) {
        super(2);
        this.$t = objectRef;
        this.l1 = dialogMethod;
        this.l0 = dialogMethod2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS582S0200000_4(PlayletPageAppWidgetGuideHolder playletPageAppWidgetGuideHolder, PlayletPageAppWidgetGuideHolder playletPageAppWidgetGuideHolder2, Function1<? super Boolean, Unit> function1) {
        super(2);
        this.$t = function1;
        this.l1 = playletPageAppWidgetGuideHolder;
        this.l0 = playletPageAppWidgetGuideHolder2;
    }
}
