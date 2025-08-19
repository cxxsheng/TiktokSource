package kotlin.jvm.internal;

import X.AbstractC1368500lbh;
import X.C1361910lR4;
import X.C1368510lbi;
import X.C1369600ldT;
import X.C1369620ldV;
import X.C1376610lom;
import X.C1376710low;
import X.C1393120mFP;
import X.C1394050mGu;
import X.C1835810xlQ;
import X.C1855070yGU;
import X.InterfaceC1393130mFQ;
import X.InterfaceC1844700xzl;
import android.content.DialogInterface;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.choosemusic.model.data.MusicListRepository;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.repository.api.FilterState;
import com.ss.android.ugc.aweme.filter.view.internal.main.FilterView;
import com.ss.android.ugc.aweme.im.face2face.group.ui.F2fGroupEnterFragment;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.PitayaTaskInfo;
import com.ss.android.ugc.aweme.search.back.SearchBackServiceImpl;
import com.ss.android.ugc.aweme.tools.beauty.impl.view.BeautyModeListView;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterUIComponent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import java.util.HashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public class ALambdaS605S0200000_29 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS605S0200000_29(C1369600ldT c1369600ldT, C1369620ldV c1369620ldV, int i) {
        super(2);
        this.$t = i;
        this.l1 = c1369600ldT;
        this.l0 = c1369620ldV;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS605S0200000_29(BeautyModeListView beautyModeListView, C1393120mFP c1393120mFP, int i) {
        super(2);
        this.$t = i;
        this.l1 = beautyModeListView;
        this.l0 = c1393120mFP;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS605S0200000_29(InfiniFilterUIComponent infiniFilterUIComponent, FilterView filterView, int i) {
        super(2);
        this.$t = i;
        this.l1 = infiniFilterUIComponent;
        this.l0 = filterView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS605S0200000_29 aLambdaS605S0200000_29, Object obj, Object obj2) {
        Observable fetcher = (Observable) obj;
        Observable cache = (Observable) obj2;
        Intrinsics.checkNotNullParameter(fetcher, "fetcher");
        Intrinsics.checkNotNullParameter(cache, "cache");
        MusicListRepository musicListRepository = (MusicListRepository) aLambdaS605S0200000_29.l1;
        if (musicListRepository.c) {
            musicListRepository.c = false;
        } else {
            AbstractC1368500lbh abstractC1368500lbh = (AbstractC1368500lbh) aLambdaS605S0200000_29.l0;
            if (Intrinsics.areEqual(abstractC1368500lbh, C1368510lbi.LIZ)) {
                Observable observableSwitchIfEmpty = cache.switchIfEmpty(fetcher);
                Intrinsics.checkNotNullExpressionValue(observableSwitchIfEmpty, "switchIfEmpty(...)");
                return observableSwitchIfEmpty;
            }
            if (!Intrinsics.areEqual(abstractC1368500lbh, new AbstractC1368500lbh() { // from class: X.0lbj
            })) {
                throw new NoWhenBranchMatchedException();
            }
        }
        return fetcher;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS605S0200000_29 aLambdaS605S0200000_29, Object obj, Object obj2) {
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter((DialogInterface) obj, "<unused var>");
        ((Ref.ObjectRef) aLambdaS605S0200000_29.l0).element = "stay";
        C1361910lR4.LIZ("search_return_window", "click_stay", ((SearchBackServiceImpl) aLambdaS605S0200000_29.l1).LIZIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS605S0200000_29 aLambdaS605S0200000_29, Object obj, Object obj2) {
        InterfaceC1393130mFQ interfaceC1393130mFQ;
        String categoryId = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        BeautyModeListView beautyModeListView = (BeautyModeListView) aLambdaS605S0200000_29.l1;
        beautyModeListView.LJJII();
        beautyModeListView.LJJIFFI(categoryId, zBooleanValue);
        beautyModeListView.LIZLLL.LIZJ();
        beautyModeListView.LIZLLL.LIZ.LIZIZ(true);
        C1394050mGu c1394050mGu = ((C1393120mFP) aLambdaS605S0200000_29.l0).LIZLLL;
        if (c1394050mGu != null && (interfaceC1393130mFQ = c1394050mGu.LIZ) != null) {
            interfaceC1393130mFQ.LIZJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS605S0200000_29 aLambdaS605S0200000_29, Object obj, Object obj2) {
        FilterBean filter = (FilterBean) obj;
        FilterState state = (FilterState) obj2;
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(state, "state");
        ((InfiniFilterUIComponent) aLambdaS605S0200000_29.l1).z0(new ALambdaS303S0300000_29((FilterView) aLambdaS605S0200000_29.l0, filter, state, 28));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS605S0200000_29(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, SearchBackServiceImpl searchBackServiceImpl) {
        super(2);
        this.$t = searchBackServiceImpl;
        this.l0 = objectRef;
        this.l1 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS605S0200000_29(F2fGroupEnterFragment f2fGroupEnterFragment, TextView textView, int i) {
        super(2);
        this.$t = i;
        this.l1 = f2fGroupEnterFragment;
        this.l0 = textView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS605S0200000_29 aLambdaS605S0200000_29, Object obj, Object obj2) {
        boolean z;
        int i;
        String str = (String) obj;
        String str2 = (String) obj2;
        ((C1369600ldT) aLambdaS605S0200000_29.l1).animate().cancel();
        C1369600ldT c1369600ldT = (C1369600ldT) aLambdaS605S0200000_29.l1;
        TimonTransmit.android_view_View_removeCallbacks(c1369600ldT, c1369600ldT.d);
        TextView mainTextView = ((C1369600ldT) aLambdaS605S0200000_29.l1).getMainTextView();
        if (str == null || str.length() == 0) {
            str = ((C1369620ldV) aLambdaS605S0200000_29.l0).LIZ;
        }
        mainTextView.setText(str);
        TextView subTextView = ((C1369600ldT) aLambdaS605S0200000_29.l1).getSubTextView();
        if (str2 == null || str2.length() == 0) {
            str2 = ((C1369620ldV) aLambdaS605S0200000_29.l0).LIZIZ;
        }
        subTextView.setText(str2);
        ((C1369600ldT) aLambdaS605S0200000_29.l1).setAlpha(0.0f);
        TextView mainTextView2 = ((C1369600ldT) aLambdaS605S0200000_29.l1).getMainTextView();
        CharSequence text = ((C1369600ldT) aLambdaS605S0200000_29.l1).getMainTextView().getText();
        if (text != null && text.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        int i2 = 8;
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        mainTextView2.setVisibility(i);
        TextView subTextView2 = ((C1369600ldT) aLambdaS605S0200000_29.l1).getSubTextView();
        CharSequence text2 = ((C1369600ldT) aLambdaS605S0200000_29.l1).getSubTextView().getText();
        if (text2 != null && text2.length() != 0) {
            i2 = 0;
        }
        subTextView2.setVisibility(i2);
        ((C1369600ldT) aLambdaS605S0200000_29.l1).setVisibility(0);
        ViewPropertyAnimator viewPropertyAnimatorAlpha = ((C1369600ldT) aLambdaS605S0200000_29.l1).animate().alpha(1.0f);
        final C1369600ldT c1369600ldT2 = (C1369600ldT) aLambdaS605S0200000_29.l1;
        final C1369620ldV c1369620ldV = (C1369620ldV) aLambdaS605S0200000_29.l0;
        viewPropertyAnimatorAlpha.withEndAction(new Runnable() { // from class: X.0ldW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1369600ldT c1369600ldT3 = c1369600ldT2;
                TimonTransmit.android_view_View_postDelayed(c1369600ldT3, c1369600ldT3.d, c1369620ldV.LJIIIIZZ);
            }
        }).setDuration(((C1369620ldV) aLambdaS605S0200000_29.l0).LJIIIZ).start();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS605S0200000_29 aLambdaS605S0200000_29, Object obj, Object obj2) {
        String str;
        Function2<? super String, ? super Function1<? super C1835810xlQ, Unit>, Unit> function2;
        String str2;
        String str3;
        String str4;
        PitayaTaskInfo pitayaTaskInfo;
        String str5 = (String) obj2;
        if (((Boolean) obj).booleanValue()) {
            F2fGroupEnterFragment f2fGroupEnterFragment = (F2fGroupEnterFragment) aLambdaS605S0200000_29.l1;
            HashMap<String, String> extParams = f2fGroupEnterFragment.wV().getExtParams();
            String str6 = null;
            if (extParams != null) {
                str = extParams.get("im_incentive_chat_pitaya");
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                HashMap<String, String> extParams2 = f2fGroupEnterFragment.wV().getExtParams();
                if (extParams2 != null) {
                    str2 = extParams2.get("im_incentive_taskid");
                } else {
                    str2 = null;
                }
                HashMap<String, String> extParams3 = f2fGroupEnterFragment.wV().getExtParams();
                if (extParams3 != null) {
                    str3 = extParams3.get("im_incentive_task_token");
                } else {
                    str3 = null;
                }
                HashMap<String, String> extParams4 = f2fGroupEnterFragment.wV().getExtParams();
                if (extParams4 != null) {
                    str4 = extParams4.get("im_incentive_task_group_id");
                } else {
                    str4 = null;
                }
                if (StringExtKt.isNotNullOrEmpty(str3)) {
                    pitayaTaskInfo = new PitayaTaskInfo();
                    pitayaTaskInfo.setTaskId(str2);
                    pitayaTaskInfo.setTaskGroupId(str4);
                    pitayaTaskInfo.setTaskToken(str3);
                } else {
                    pitayaTaskInfo = null;
                }
                InterfaceC1844700xzl interfaceC1844700xzlLJ = C1855070yGU.LIZIZ.LJ();
                HashMap<String, String> extParams5 = f2fGroupEnterFragment.wV().getExtParams();
                if (extParams5 != null) {
                    str6 = extParams5.get("im_incentive_from");
                }
                interfaceC1844700xzlLJ.LJI(str5, str6, pitayaTaskInfo);
            }
            C1376710low callback = ((F2fGroupEnterFragment) aLambdaS605S0200000_29.l1).wV().getCallback();
            if (callback != null && (function2 = callback.LIZ) != null) {
                function2.invoke(str5, new ALambdaS502S0200000_29((TextView) aLambdaS605S0200000_29.l0, (F2fGroupEnterFragment) aLambdaS605S0200000_29.l1, 34));
            }
            ((F2fGroupEnterFragment) aLambdaS605S0200000_29.l1).wV().getTicket();
            EventBusWrapper.post(new C1376610lom(str5));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS605S0200000_29 r7, java.lang.Object r8, java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS605S0200000_29.invoke$4(kotlin.jvm.internal.ALambdaS605S0200000_29, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS605S0200000_29(MusicListRepository musicListRepository, AbstractC1368500lbh abstractC1368500lbh, int i) {
        super(2);
        this.$t = i;
        this.l1 = musicListRepository;
        this.l0 = abstractC1368500lbh;
    }
}
