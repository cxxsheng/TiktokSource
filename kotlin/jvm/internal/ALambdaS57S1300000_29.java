package kotlin.jvm.internal;

import X.C1365660lX7;
import X.C1402430mUQ;
import X.C1776250wDM;
import X.C1852870yCw;
import X.C1852920yD1;
import X.C19294910Tw;
import X.C958530awS;
import X.InterfaceC1406130maO;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.closefriends.MomentPageEnterParamsBuilder;
import com.ss.android.ugc.aweme.closefriends.moment.presenter.NotSeeHimPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.utils.ShareVideoDownloader;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes24.dex */
public class ALambdaS57S1300000_29 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS57S1300000_29 aLambdaS57S1300000_29, Object obj) {
        String string;
        Aweme aweme;
        C1402430mUQ c1402430mUQ;
        Aweme aweme2;
        User author;
        String strLIZJ;
        Aweme aweme3;
        User author2;
        NotSeeHimPresenter.LIZIZ.remove(aLambdaS57S1300000_29.s0);
        ((C1365660lX7) aLambdaS57S1300000_29.l3).getClass();
        FragmentActivity fragmentActivity = (FragmentActivity) aLambdaS57S1300000_29.l1;
        String authorUid = null;
        if (fragmentActivity != null) {
            Object[] objArr = new Object[1];
            C1402430mUQ c1402430mUQ2 = (C1402430mUQ) aLambdaS57S1300000_29.l2;
            if (c1402430mUQ2 != null && (aweme3 = c1402430mUQ2.LIZ) != null && (author2 = aweme3.getAuthor()) != null) {
                strLIZJ = C19294910Tw.LIZJ(author2, true, true);
            } else {
                strLIZJ = null;
            }
            objArr[0] = strLIZJ;
            string = fragmentActivity.getString(R.string.__res_0x7f112d88, objArr);
        } else {
            string = null;
        }
        DmtToast.makeNeutralToast((FragmentActivity) aLambdaS57S1300000_29.l1, string).show();
        NotSeeHimPresenter notSeeHimPresenter = NotSeeHimPresenter.LIZ;
        C1365660lX7 c1365660lX7 = (C1365660lX7) aLambdaS57S1300000_29.l3;
        notSeeHimPresenter.getClass();
        if (c1365660lX7.LIZJ != null && (c1402430mUQ = c1365660lX7.LIZIZ) != null && (aweme2 = c1402430mUQ.LIZ) != null && (author = aweme2.getAuthor()) != null) {
            String uid = author.getUid();
            if (uid == null) {
                uid = "";
            }
            EventBusWrapper.post(new C958530awS(uid));
        }
        C1365660lX7 c1365660lX72 = (C1365660lX7) aLambdaS57S1300000_29.l3;
        Function3<? super String, ? super Integer, ? super Integer, Unit> function3 = c1365660lX72.LIZLLL;
        if (function3 != null) {
            C1402430mUQ c1402430mUQ3 = c1365660lX72.LIZIZ;
            if (c1402430mUQ3 != null && (aweme = c1402430mUQ3.LIZ) != null) {
                authorUid = aweme.getAuthorUid();
            }
            function3.invoke(authorUid, 1, 2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS57S1300000_29 aLambdaS57S1300000_29, Object obj) {
        boolean z;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[downloadStreamVideo] tryUseLocalCacheFile localCacheFile:");
        sb.append(it);
        sb.append(" isMain:: ");
        boolean z2 = true;
        if (ThreadMethodProxy.currentThread().getId() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()).getId()) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ToolsLogUtil.i(c1776250wDM, "ShareVideoDownloader", StringBuilderCache.release(sb));
        final ShareVideoDownloader shareVideoDownloader = (ShareVideoDownloader) aLambdaS57S1300000_29.l3;
        final List list = (List) aLambdaS57S1300000_29.l2;
        final String str = aLambdaS57S1300000_29.s0;
        final Aweme aweme = (Aweme) aLambdaS57S1300000_29.l1;
        shareVideoDownloader.getClass();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[tryCopyVideoCacheFromPlayer] downloadFileName:");
        sb2.append(str);
        sb2.append(" cacheFileName:");
        sb2.append(it);
        sb2.append(" isMain:: ");
        if (ThreadMethodProxy.currentThread().getId() != ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()).getId()) {
            z2 = false;
        }
        sb2.append(z2);
        ToolsLogUtil.i(c1776250wDM, "ShareVideoDownloader", StringBuilderCache.release(sb2));
        if (!TextUtils.isEmpty(it)) {
            return ShareVideoDownloader.LIZ(shareVideoDownloader, str, it);
        }
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0m52
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<C1386670m50> it2) {
                String str2;
                String str3;
                Intrinsics.checkNotNullParameter(it2, "it");
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                List<String> list2 = list;
                String str4 = "";
                if (list2 == null || (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list2)) == null) {
                    str2 = "";
                }
                List<String> list3 = list;
                if (list3 != null && (str3 = (String) CollectionsKt___CollectionsKt.lastOrNull((List) list3)) != null) {
                    str4 = str3;
                }
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = (T) new C1386670m50(null, 0L, 0L, str2, str2, str4, 7);
                Aweme aweme2 = aweme;
                final String str5 = str;
                final ShareVideoDownloader shareVideoDownloader2 = shareVideoDownloader;
                final String str6 = str2;
                C13T6 c13t6 = new C13T6() { // from class: X.0m4z
                    @Override // X.C13T6
                    public final void LIZ(int i) {
                        boolean z3;
                        C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("[tryCopyVideoCacheFromPlayer] onCopyError type:");
                        sb3.append(i);
                        sb3.append(" isMain:: ");
                        if (ThreadMethodProxy.currentThread().getId() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()).getId()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        sb3.append(z3);
                        ToolsLogUtil.i(c1776250wDM2, "ShareVideoDownloader", StringBuilderCache.release(sb3));
                        shareVideoDownloader2.LIZLLL(str5, objectRef.element);
                        it2.onNext(objectRef.element);
                        it2.onComplete();
                    }

                    @Override // X.C13T6
                    public final void LIZIZ(long j, long j2, String str7) {
                        boolean z3;
                        C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("[tryCopyVideoCacheFromPlayer] onFileInfo mediaSize:");
                        sb3.append(j);
                        sb3.append(" cacheSizeFromZero:");
                        sb3.append(j2);
                        sb3.append(" isMain:: ");
                        if (ThreadMethodProxy.currentThread().getId() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()).getId()) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        sb3.append(z3);
                        ToolsLogUtil.i(c1776250wDM2, "ShareVideoDownloader", StringBuilderCache.release(sb3));
                        C1386670m50 c1386670m50 = objectRef.element;
                        String str8 = str5;
                        String str9 = str6;
                        C1386670m50 c1386670m502 = c1386670m50;
                        if (j != j2) {
                            str8 = str9;
                        }
                        c1386670m502.LJ = str8;
                        c1386670m502.LIZJ = j;
                        c1386670m502.LIZIZ = j2;
                    }

                    @Override // X.C13T6
                    public final void onCopyComplete(boolean z3, int i, String str7) {
                        boolean z4;
                        C1776250wDM c1776250wDM2 = C1776250wDM.LIZIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("[tryCopyVideoCacheFromPlayer] onCopyComplete isSuccess:");
                        sb3.append(z3);
                        sb3.append(" errorCode:");
                        sb3.append(i);
                        sb3.append(" isMain:: ");
                        if (ThreadMethodProxy.currentThread().getId() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()).getId()) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        sb3.append(z4);
                        ToolsLogUtil.i(c1776250wDM2, "ShareVideoDownloader", StringBuilderCache.release(sb3));
                        if (z3) {
                            if (!booleanRef.element) {
                                C1386670m50 c1386670m50 = objectRef.element;
                                if (c1386670m50.LIZIZ < c1386670m50.LIZJ) {
                                    shareVideoDownloader2.LIZLLL(str5, c1386670m50);
                                }
                                it2.onNext(objectRef.element);
                                it2.onComplete();
                            }
                            booleanRef.element = true;
                            return;
                        }
                        shareVideoDownloader2.LIZLLL(str5, objectRef.element);
                        it2.onNext(objectRef.element);
                        it2.onComplete();
                    }
                };
                SimVideoUrlModel simVideoUrlModelLIZJ = C13S7.LIZJ(null, aweme2);
                IVideoPreloadManager iVideoPreloadManagerLIZ = C13U1.LIZ();
                if (iVideoPreloadManagerLIZ != null) {
                    iVideoPreloadManagerLIZ.LJIIL(simVideoUrlModelLIZJ, str5, true, true, c13t6);
                }
            }
        });
        Intrinsics.checkNotNull(observableCreate);
        return observableCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS57S1300000_29 aLambdaS57S1300000_29, Object obj) {
        String strLJJJIL;
        String strLJJI;
        View view;
        Integer numLJJIFFI;
        String str;
        boolean z;
        String strLJIJJ;
        boolean z2;
        String str2;
        String strLJJIII;
        int iIntValue;
        long jLongValue;
        Long lLJIL;
        MomentPageEnterParamsBuilder MomentPageEnterParamsBuilder = (MomentPageEnterParamsBuilder) obj;
        Intrinsics.checkNotNullParameter(MomentPageEnterParamsBuilder, "$this$MomentPageEnterParamsBuilder");
        InterfaceC1406130maO interfaceC1406130maOLJL = ((C1852920yD1) aLambdaS57S1300000_29.l3).LJL();
        Integer numLJJIIZ = null;
        if (interfaceC1406130maOLJL != null) {
            strLJJJIL = interfaceC1406130maOLJL.LJJJIL((C1852870yCw) aLambdaS57S1300000_29.l2, (Integer) aLambdaS57S1300000_29.l1);
        } else {
            strLJJJIL = null;
        }
        MomentPageEnterParamsBuilder.setEnterFrom(strLJJJIL);
        MomentPageEnterParamsBuilder.setUserId(aLambdaS57S1300000_29.s0);
        InterfaceC1406130maO interfaceC1406130maOLJL2 = ((C1852920yD1) aLambdaS57S1300000_29.l3).LJL();
        if (interfaceC1406130maOLJL2 != null) {
            strLJJI = interfaceC1406130maOLJL2.LJJI((C1852870yCw) aLambdaS57S1300000_29.l2);
        } else {
            strLJJI = null;
        }
        MomentPageEnterParamsBuilder.setInsertedAwemeId(strLJJI);
        C1852920yD1 c1852920yD1 = (C1852920yD1) aLambdaS57S1300000_29.l3;
        RemoteImageView remoteImageView = c1852920yD1.LJIIL;
        boolean z3 = false;
        if (remoteImageView != null && remoteImageView.getVisibility() == 0) {
            view = c1852920yD1.LJIIL;
        } else {
            view = c1852920yD1.LJIIJJI;
        }
        MomentPageEnterParamsBuilder.setViewToAnim(view);
        MomentPageEnterParamsBuilder.setViewToAnimAvatar(((C1852920yD1) aLambdaS57S1300000_29.l3).LJIILIIL);
        MomentPageEnterParamsBuilder.setViewToAnimContent(((C1852920yD1) aLambdaS57S1300000_29.l3).LJIILJJIL);
        InterfaceC1406130maO interfaceC1406130maOLJL3 = ((C1852920yD1) aLambdaS57S1300000_29.l3).LJL();
        if (interfaceC1406130maOLJL3 != null) {
            numLJJIFFI = interfaceC1406130maOLJL3.LJJIFFI((C1852870yCw) aLambdaS57S1300000_29.l2);
        } else {
            numLJJIFFI = null;
        }
        MomentPageEnterParamsBuilder.setRelationTag(numLJJIFFI);
        InterfaceC1406130maO interfaceC1406130maOLJL4 = ((C1852920yD1) aLambdaS57S1300000_29.l3).LJL();
        if (interfaceC1406130maOLJL4 != null) {
            interfaceC1406130maOLJL4.LJJIL((C1852870yCw) aLambdaS57S1300000_29.l2);
            str = "close_friends_moment";
        } else {
            str = null;
        }
        MomentPageEnterParamsBuilder.setShootWay(str);
        InterfaceC1406130maO interfaceC1406130maOLJL5 = ((C1852920yD1) aLambdaS57S1300000_29.l3).LJL();
        if (interfaceC1406130maOLJL5 != null && interfaceC1406130maOLJL5.LJJJJLI((Integer) aLambdaS57S1300000_29.l1)) {
            z = true;
        } else {
            z = false;
        }
        MomentPageEnterParamsBuilder.setNeedShowReadItemCover(z);
        InterfaceC1406130maO interfaceC1406130maOLJL6 = ((C1852920yD1) aLambdaS57S1300000_29.l3).LJL();
        if (interfaceC1406130maOLJL6 != null) {
            strLJIJJ = interfaceC1406130maOLJL6.LJIJJ((C1852870yCw) aLambdaS57S1300000_29.l2, (Integer) aLambdaS57S1300000_29.l1);
        } else {
            strLJIJJ = null;
        }
        MomentPageEnterParamsBuilder.setEnterType(strLJIJJ);
        MomentPageEnterParamsBuilder.setShowShareAnimEnter(true);
        MomentPageEnterParamsBuilder.setShowShareAnimExit(true);
        InterfaceC1406130maO interfaceC1406130maOLJL7 = ((C1852920yD1) aLambdaS57S1300000_29.l3).LJL();
        if (interfaceC1406130maOLJL7 != null && interfaceC1406130maOLJL7.LJIILL()) {
            z2 = true;
        } else {
            z2 = false;
        }
        MomentPageEnterParamsBuilder.setFromUpdateNoticeBobble(z2);
        InterfaceC1406130maO interfaceC1406130maOLJL8 = ((C1852920yD1) aLambdaS57S1300000_29.l3).LJL();
        if (interfaceC1406130maOLJL8 != null) {
            interfaceC1406130maOLJL8.getPreviousPage();
            str2 = "message";
        } else {
            str2 = null;
        }
        MomentPageEnterParamsBuilder.setPreviousPage(str2);
        InterfaceC1406130maO interfaceC1406130maOLJL9 = ((C1852920yD1) aLambdaS57S1300000_29.l3).LJL();
        if (interfaceC1406130maOLJL9 != null) {
            strLJJIII = interfaceC1406130maOLJL9.LJJIII((C1852870yCw) aLambdaS57S1300000_29.l2, (Integer) aLambdaS57S1300000_29.l1);
        } else {
            strLJJIII = null;
        }
        MomentPageEnterParamsBuilder.setCircleSource(strLJJIII);
        Integer num = (Integer) aLambdaS57S1300000_29.l1;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        MomentPageEnterParamsBuilder.setColorRingReadStatus(iIntValue);
        InterfaceC1406130maO interfaceC1406130maOLJL10 = ((C1852920yD1) aLambdaS57S1300000_29.l3).LJL();
        if (interfaceC1406130maOLJL10 != null) {
            interfaceC1406130maOLJL10.LJJIZ((C1852870yCw) aLambdaS57S1300000_29.l2);
        }
        MomentPageEnterParamsBuilder.setLandingToNotesTab(false);
        InterfaceC1406130maO interfaceC1406130maOLJL11 = ((C1852920yD1) aLambdaS57S1300000_29.l3).LJL();
        if (interfaceC1406130maOLJL11 != null) {
            numLJJIIZ = interfaceC1406130maOLJL11.LJJIIZ((Integer) aLambdaS57S1300000_29.l1);
        }
        MomentPageEnterParamsBuilder.setInnersource(numLJJIIZ);
        InterfaceC1406130maO interfaceC1406130maOLJL12 = ((C1852920yD1) aLambdaS57S1300000_29.l3).LJL();
        if (interfaceC1406130maOLJL12 != null && (lLJIL = interfaceC1406130maOLJL12.LJIL((C1852870yCw) aLambdaS57S1300000_29.l2)) != null) {
            jLongValue = lLJIL.longValue();
        } else {
            jLongValue = 0;
        }
        MomentPageEnterParamsBuilder.setClickEntryTimeStamp(jLongValue);
        InterfaceC1406130maO interfaceC1406130maOLJL13 = ((C1852920yD1) aLambdaS57S1300000_29.l3).LJL();
        if (interfaceC1406130maOLJL13 != null && interfaceC1406130maOLJL13.LJJJJL((C1852870yCw) aLambdaS57S1300000_29.l2, (Integer) aLambdaS57S1300000_29.l1)) {
            z3 = true;
        }
        MomentPageEnterParamsBuilder.setNeedFrameHolder(Boolean.valueOf(z3));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS57S1300000_29(C1852920yD1 c1852920yD1, Integer num, C1852870yCw c1852870yCw, String str, int i) {
        super(1);
        this.$t = i;
        this.l3 = c1852920yD1;
        this.l1 = num;
        this.l2 = c1852870yCw;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS57S1300000_29(String str, C1365660lX7 c1365660lX7, C1402430mUQ c1402430mUQ, FragmentActivity fragmentActivity, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l3 = c1365660lX7;
        this.l2 = c1402430mUQ;
        this.l1 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS57S1300000_29(ShareVideoDownloader shareVideoDownloader, ShareVideoDownloader shareVideoDownloader2, List<String> list, String str, Aweme aweme) {
        super(1);
        this.$t = aweme;
        this.l3 = shareVideoDownloader;
        this.l2 = shareVideoDownloader2;
        this.s0 = list;
        this.l1 = str;
    }
}
