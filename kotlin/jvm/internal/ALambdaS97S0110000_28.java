package kotlin.jvm.internal;

import X.C01NW;
import X.C02HC;
import X.C0VSS;
import X.C1305620jyH;
import X.C1325190kTq;
import X.C1325200kTr;
import X.C423120Gbj;
import X.C819590Vyk;
import X.C821360W3v;
import X.InterfaceC1309670k4o;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.category.utils.CoroutinesUtilsKt;
import com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment;
import com.ss.android.ugc.aweme.challenge.ui.ChallengeDetailFragment$gotoRecord$1;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.CommerceChallengeTask;
import com.ss.android.ugc.aweme.discover.model.CommerceShoppingCartDetail;
import com.ss.android.ugc.aweme.discover.model.TaskAnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.nationaltask.api.CommerceShoppingCartDetailApi;
import com.ss.android.ugc.aweme.profile.model.VisitorViewModel;
import com.ss.android.ugc.aweme.profile.ui.header.VisitorModeButtonHandler;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.outside.IAvOutsideService;
import com.ss.android.ugc.aweme.teen.commonfeed.more.TeenMoreBehaviorFactoryV2;
import com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.TeenRecommendFeedPresenter;
import com.ss.android.ugc.aweme.teen.recommendfeed.fetchfeed.model.TeenFeedItemList;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.LogPb;
import com.ss.android.ugc.aweme.topic.util.ServiceDelegateUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class ALambdaS97S0110000_28 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public boolean z1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS97S0110000_28 aLambdaS97S0110000_28, Object obj) throws JSONException {
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((ICastSourceUIDepend) aLambdaS97S0110000_28.l0).appendLogExtra(it);
        it.put("has_bubble", aLambdaS97S0110000_28.z1 ? 1 : 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS97S0110000_28 aLambdaS97S0110000_28, Object obj) {
        int i;
        MutableLiveData<Boolean> mutableLiveDataYk1;
        Throwable th = (Throwable) obj;
        VisitorModeButtonHandler visitorModeButtonHandler = (VisitorModeButtonHandler) aLambdaS97S0110000_28.l0;
        visitorModeButtonHandler.LIZJ = false;
        if (th == null) {
            visitorModeButtonHandler.LIZIZ.invoke();
            VisitorViewModel visitorViewModel = ((VisitorModeButtonHandler) aLambdaS97S0110000_28.l0).LJII;
            if (visitorViewModel != null && (mutableLiveDataYk1 = visitorViewModel.Yk1()) != null) {
                mutableLiveDataYk1.postValue(Boolean.TRUE);
            }
        } else {
            Application application = ApplicationHolder.getApplication();
            if (aLambdaS97S0110000_28.z1) {
                i = R.string.__res_0x7f11316d;
            } else {
                i = R.string.__res_0x7f11315b;
            }
            C819590Vyk.LJFF(application, th, i);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS97S0110000_28 aLambdaS97S0110000_28, Object obj) {
        Long lValueOf;
        Throwable th = (Throwable) obj;
        C1325190kTq value = ((C1325200kTr) aLambdaS97S0110000_28.l0).s.getValue();
        if (value != null) {
            value.LJJI(aLambdaS97S0110000_28.z1);
        }
        ((C1325200kTr) aLambdaS97S0110000_28.l0).u.setValue(Boolean.FALSE);
        C1325200kTr c1325200kTr = (C1325200kTr) aLambdaS97S0110000_28.l0;
        C1325190kTq c1325190kTq = (C1325190kTq) c1325200kTr.f3175t.getValue();
        if (c1325190kTq != null) {
            lValueOf = Long.valueOf(c1325190kTq.LJIIIZ());
        } else {
            lValueOf = null;
        }
        c1325200kTr.Zk1(false, -1, String.valueOf(lValueOf), th.getMessage(), "", 13, !aLambdaS97S0110000_28.z1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS97S0110000_28 aLambdaS97S0110000_28, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1305620jyH c1305620jyH = C1305620jyH.LIZIZ;
        if (!c1305620jyH.hasLogin()) {
            c1305620jyH.showLogin(((TeenMoreBehaviorFactoryV2) aLambdaS97S0110000_28.l0).LIZ.getActivity(), ((TeenMoreBehaviorFactoryV2) aLambdaS97S0110000_28.l0).LIZIZ.LIZLLL, "click_block", null, null);
        } else {
            InterfaceC1309670k4o blockListener = ((TeenMoreBehaviorFactoryV2) aLambdaS97S0110000_28.l0).LIZ.getBlockListener();
            if (blockListener != null) {
                blockListener.LIZ(aLambdaS97S0110000_28.z1);
            }
        }
        ((TeenMoreBehaviorFactoryV2) aLambdaS97S0110000_28.l0).LIZ.dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS97S0110000_28 aLambdaS97S0110000_28, Object obj) {
        CommerceChallengeTask commerceChallengeTask;
        TaskAnchorInfo anchor;
        final IExternalService execute = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(execute, "$this$execute");
        final ChallengeDetailFragment challengeDetailFragment = (ChallengeDetailFragment) aLambdaS97S0110000_28.l0;
        final boolean z = aLambdaS97S0110000_28.z1;
        challengeDetailFragment.getClass();
        Object value = ServiceDelegateUtils.LJFF.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (((IAvOutsideService) value).abTestService().needLoginBeforeRecord()) {
            String string = challengeDetailFragment.getString(R.string.__res_0x7f1181fe);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Context context = challengeDetailFragment.getContext();
            C0VSS c0vss = new C0VSS();
            c0vss.LIZ.putString("login_title", string);
            AccountProxyService.showLogin(context, "challenge", "click_challenge_shoot", c0vss.LIZ);
        } else if (execute.publishService().checkIsAlreadyPublished(challengeDetailFragment.getContext())) {
            Challenge challenge = challengeDetailFragment.s;
            if (challenge != null && (commerceChallengeTask = challenge.getCommerceChallengeTask()) != null && (anchor = commerceChallengeTask.getAnchor()) != null && anchor.getType() == 3) {
                challengeDetailFragment.getMStatusView().showOnRefresh(false);
                Object value2 = CommerceShoppingCartDetailApi.LIZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                Futures.addCallback(((CommerceShoppingCartDetailApi.ICommerceShoppingCartDetailApi) value2).getCommerceShoppingCartDetail(), new FutureCallback<CommerceShoppingCartDetail>() { // from class: X.0kdc
                    @Override // com.google.common.util.concurrent.FutureCallback
                    public final void onFailure(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        challengeDetailFragment.getMStatusView().reset(true);
                        DmtToast.makeNeutralToast(challengeDetailFragment.getContext(), R.string.__res_0x7f1110ee).show();
                    }

                    /* JADX WARN: Removed duplicated region for block: B:50:0x00dc  */
                    @Override // com.google.common.util.concurrent.FutureCallback
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onSuccess(com.ss.android.ugc.aweme.discover.model.CommerceShoppingCartDetail r20) {
                        /*
                            Method dump skipped, instructions count: 295
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1331250kdc.onSuccess(java.lang.Object):void");
                    }
                }, MainThreadExecutor.INSTANCE);
            } else {
                CoroutinesUtilsKt.LJIIJJI(new ChallengeDetailFragment$gotoRecord$1(challengeDetailFragment, execute, z, null));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS97S0110000_28 aLambdaS97S0110000_28, Object obj) {
        Long lValueOf;
        C423120Gbj c423120Gbj = (C423120Gbj) obj;
        Long lValueOf2 = null;
        String imprId = null;
        if (c423120Gbj.LIZJ() != 0) {
            C1325190kTq value = ((C1325200kTr) aLambdaS97S0110000_28.l0).s.getValue();
            if (value != null) {
                value.LJJI(aLambdaS97S0110000_28.z1);
            }
            ((C1325200kTr) aLambdaS97S0110000_28.l0).u.setValue(Boolean.FALSE);
            DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), c423120Gbj.LIZLLL()).show();
            C1325200kTr c1325200kTr = (C1325200kTr) aLambdaS97S0110000_28.l0;
            C1325190kTq c1325190kTq = (C1325190kTq) c1325200kTr.f3175t.getValue();
            if (c1325190kTq != null) {
                lValueOf = Long.valueOf(c1325190kTq.LJIIIZ());
            } else {
                lValueOf = null;
            }
            String strValueOf = String.valueOf(lValueOf);
            boolean z = !aLambdaS97S0110000_28.z1;
            Integer numValueOf = Integer.valueOf(c423120Gbj.LIZJ());
            String strLIZLLL = c423120Gbj.LIZLLL();
            LogPb logPbLIZIZ = c423120Gbj.LIZIZ();
            if (logPbLIZIZ != null) {
                imprId = logPbLIZIZ.getImprId();
            }
            c1325200kTr.Zk1(false, numValueOf, strValueOf, strLIZLLL, imprId, 13, z);
        } else {
            C1325200kTr c1325200kTr2 = (C1325200kTr) aLambdaS97S0110000_28.l0;
            C1325190kTq c1325190kTq2 = (C1325190kTq) c1325200kTr2.f3175t.getValue();
            if (c1325190kTq2 != null) {
                lValueOf2 = Long.valueOf(c1325190kTq2.LJIIIZ());
            }
            c1325200kTr2.Zk1(true, 0, String.valueOf(lValueOf2), "", "", 13, !aLambdaS97S0110000_28.z1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS97S0110000_28 aLambdaS97S0110000_28, Object obj) {
        Integer statusCode;
        TeenFeedItemList teenFeedItemList = (TeenFeedItemList) obj;
        ((TeenRecommendFeedPresenter) aLambdaS97S0110000_28.l0).LJII = false;
        if (teenFeedItemList != null && (statusCode = teenFeedItemList.getStatusCode()) != null && statusCode.intValue() == 0) {
            List<Aweme> listLIZ = C01NW.LIZ(teenFeedItemList.getItems(), false);
            if (TypeIntrinsics.isMutableList(listLIZ) && listLIZ != null && !listLIZ.isEmpty()) {
                LogPbBean logPb = teenFeedItemList.getLogPb();
                if (logPb != null && !TextUtils.isEmpty(logPb.getImprId())) {
                    teenFeedItemList.setRequestId(logPb.getImprId());
                }
                C821360W3v.LIZ("homepage_hot", listLIZ);
                C02HC.LIZ(listLIZ);
                ArrayList arrayList = new ArrayList();
                if (aLambdaS97S0110000_28.z1) {
                    Integer value = ((TeenRecommendFeedPresenter) aLambdaS97S0110000_28.l0).LJII().l.getValue();
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Int");
                    int iIntValue = value.intValue();
                    List<Aweme> value2 = ((TeenRecommendFeedPresenter) aLambdaS97S0110000_28.l0).LJII().a.getValue();
                    if (value2 != null) {
                        if (value2.size() > iIntValue && iIntValue >= 0) {
                            arrayList.addAll(value2.subList(0, iIntValue + 1));
                        } else {
                            arrayList.addAll(value2);
                        }
                    }
                } else {
                    List<Aweme> value3 = ((TeenRecommendFeedPresenter) aLambdaS97S0110000_28.l0).LJII().a.getValue();
                    if (value3 != null) {
                        arrayList.addAll(value3);
                    }
                }
                arrayList.addAll(listLIZ);
                ((TeenRecommendFeedPresenter) aLambdaS97S0110000_28.l0).LIZLLL(listLIZ, false);
                ((TeenRecommendFeedPresenter) aLambdaS97S0110000_28.l0).LJII().a.setValue(arrayList);
                ((TeenRecommendFeedPresenter) aLambdaS97S0110000_28.l0).LJII().e.setValue(0);
            } else {
                ((TeenRecommendFeedPresenter) aLambdaS97S0110000_28.l0).LJII().e.setValue(-1);
            }
        } else {
            ((TeenRecommendFeedPresenter) aLambdaS97S0110000_28.l0).LJII().e.setValue(-2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS97S0110000_28(TeenMoreBehaviorFactoryV2 teenMoreBehaviorFactoryV2, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = teenMoreBehaviorFactoryV2;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS97S0110000_28(C1325200kTr c1325200kTr, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1325200kTr;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS97S0110000_28(ICastSourceUIDepend iCastSourceUIDepend, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = iCastSourceUIDepend;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS97S0110000_28(TeenRecommendFeedPresenter teenRecommendFeedPresenter, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = teenRecommendFeedPresenter;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS97S0110000_28(VisitorModeButtonHandler visitorModeButtonHandler, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = visitorModeButtonHandler;
        this.z1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS97S0110000_28(ChallengeDetailFragment challengeDetailFragment, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = challengeDetailFragment;
        this.z1 = z;
    }
}
