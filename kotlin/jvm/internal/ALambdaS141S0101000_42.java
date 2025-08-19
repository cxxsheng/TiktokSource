package kotlin.jvm.internal;

import X.C1378505Ky;
import X.C20778616Cn;
import X.C20799716Kq;
import X.InterpolatorC699100RNp;
import android.animation.ObjectAnimator;
import android.view.View;
import com.bytedance.jedi.arch.ext.list.DiffableAdapter;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce.sdk.collection.CollectionGood;
import com.ss.android.ugc.aweme.commerce.sdk.collection.CollectionGoodResponse;
import com.ss.android.ugc.aweme.commerce.sdk.collection.GoodListViewModel;
import com.ss.android.ugc.aweme.location.permission.guide.GuideAnimUtil;
import com.ss.android.ugc.aweme.openplatform.api.model.AuthJsbType;
import com.ss.android.ugc.aweme.openplatform.ui.AuthPageDialog;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel;
import com.ss.android.ugc.aweme.poi.rate.adapter.PoiOrderRateAdapter;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes38.dex */
public class ALambdaS141S0101000_42 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS141S0101000_42 aLambdaS141S0101000_42, Object obj) {
        String reportName;
        EventMapBuilder mobFloatGuideEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(mobFloatGuideEvent, "$this$mobFloatGuideEvent");
        GuideAnimUtil.AnimType animType = (GuideAnimUtil.AnimType) aLambdaS141S0101000_42.l0;
        if (animType == null || (reportName = animType.getReportName()) == null) {
            reportName = "undefined";
        }
        mobFloatGuideEvent.appendParam("guide_type", reportName);
        mobFloatGuideEvent.appendParam("show_result", aLambdaS141S0101000_42.i1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS141S0101000_42 aLambdaS141S0101000_42, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        int i = aLambdaS141S0101000_42.i1;
        boolean z = false;
        int i2 = 2;
        C20778616Cn c20778616Cn = (C20778616Cn) DiffableAdapter.DefaultImpls.getItem$default((PoiOrderRateAdapter) aLambdaS141S0101000_42.l0, iIntValue, false, 2, null);
        if (c20778616Cn != null) {
            i2 = c20778616Cn.LIZJ;
        }
        if (i == i2) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS141S0101000_42 aLambdaS141S0101000_42, Object obj) {
        C20799716Kq c20799716Kq;
        int iIntValue;
        Integer score;
        CollectionGoodResponse resp = (CollectionGoodResponse) obj;
        Intrinsics.checkNotNullParameter(resp, "resp");
        ((GoodListViewModel) aLambdaS141S0101000_42.l0).f.postValue(resp.LIZIZ());
        ((GoodListViewModel) aLambdaS141S0101000_42.l0).g = resp.LIZLLL();
        List<CollectionGood> listLIZ = resp.LIZ();
        int iIntValue2 = 0;
        if (resp.LJ()) {
            boolean zLIZJ = resp.LIZJ();
            int i = aLambdaS141S0101000_42.i1 + 20;
            Integer score2 = ((CollectionGood) CollectionsKt___CollectionsKt.last((List) resp.LIZ())).getScore();
            if (score2 != null) {
                iIntValue2 = score2.intValue();
            }
            c20799716Kq = new C20799716Kq(zLIZJ, i, iIntValue2);
        } else {
            int i2 = aLambdaS141S0101000_42.i1 + 20;
            if ((!resp.LIZ().isEmpty()) && (score = ((CollectionGood) CollectionsKt___CollectionsKt.last((List) resp.LIZ())).getScore()) != null) {
                iIntValue = score.intValue();
            } else {
                iIntValue = 0;
            }
            c20799716Kq = new C20799716Kq(false, i2, iIntValue);
        }
        return TuplesKt.to(listLIZ, c20799716Kq);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS141S0101000_42 aLambdaS141S0101000_42, Object obj) {
        C20799716Kq c20799716Kq;
        int iIntValue;
        Integer score;
        CollectionGoodResponse resp = (CollectionGoodResponse) obj;
        Intrinsics.checkNotNullParameter(resp, "resp");
        ((GoodListViewModel) aLambdaS141S0101000_42.l0).f.postValue(resp.LIZIZ());
        List<CollectionGood> listLIZ = resp.LIZ();
        int iIntValue2 = 0;
        if (resp.LJ()) {
            boolean zLIZJ = resp.LIZJ();
            int i = aLambdaS141S0101000_42.i1 + 20;
            Integer score2 = ((CollectionGood) CollectionsKt___CollectionsKt.last((List) resp.LIZ())).getScore();
            if (score2 != null) {
                iIntValue2 = score2.intValue();
            }
            c20799716Kq = new C20799716Kq(zLIZJ, i, iIntValue2);
        } else {
            int i2 = aLambdaS141S0101000_42.i1 + 20;
            if ((!resp.LIZ().isEmpty()) && (score = ((CollectionGood) CollectionsKt___CollectionsKt.last((List) resp.LIZ())).getScore()) != null) {
                iIntValue = score.intValue();
            } else {
                iIntValue = 0;
            }
            c20799716Kq = new C20799716Kq(false, i2, iIntValue);
        }
        return TuplesKt.to(listLIZ, c20799716Kq);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS141S0101000_42 aLambdaS141S0101000_42, Object obj) {
        AuthLevelViewModel authLevelViewModel;
        int horizontalDialogWidth;
        float f;
        float fLIZ;
        float f2;
        AuthLevelViewModel authLevelViewModel2;
        AuthJsbType authJsbType = null;
        if (((Boolean) obj).booleanValue()) {
            if (aLambdaS141S0101000_42.i1 == 0 && (authLevelViewModel2 = ((AuthPageDialog) aLambdaS141S0101000_42.l0).authLeveModel) != null) {
                authLevelViewModel2.yl1("aweme_auth_question_info_push_show", null, false);
            }
            AuthPageDialog authPageDialog = (AuthPageDialog) aLambdaS141S0101000_42.l0;
            if (!authPageDialog.isHorizontal) {
                View view = authPageDialog.getView();
                if (view != null) {
                    int height = view.getHeight();
                    int i = aLambdaS141S0101000_42.i1;
                    AuthPageDialog authPageDialog2 = (AuthPageDialog) aLambdaS141S0101000_42.l0;
                    if (i != 0) {
                        if (i != 1) {
                            f2 = 0.0f;
                            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(authPageDialog2.getView(), "translationY", f2);
                            objectAnimatorOfFloat.setInterpolator(new InterpolatorC699100RNp(0.46f, 0.0f, 0.18f, 1.0f));
                            objectAnimatorOfFloat.setDuration(260L);
                            objectAnimatorOfFloat.start();
                        } else {
                            f = height;
                            fLIZ = C1378505Ky.LIZ(137);
                        }
                    } else {
                        f = height;
                        fLIZ = C1378505Ky.LIZ(158);
                    }
                    f2 = f - fLIZ;
                    if (f2 < 0.0f) {
                        f2 = 0.0f;
                    }
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(authPageDialog2.getView(), "translationY", f2);
                    objectAnimatorOfFloat2.setInterpolator(new InterpolatorC699100RNp(0.46f, 0.0f, 0.18f, 1.0f));
                    objectAnimatorOfFloat2.setDuration(260L);
                    objectAnimatorOfFloat2.start();
                }
            } else {
                View view2 = authPageDialog.getView();
                int[] iArr = new int[1];
                AuthPageDialog authPageDialog3 = (AuthPageDialog) aLambdaS141S0101000_42.l0;
                AuthLevelViewModel authLevelViewModel3 = authPageDialog3.authLeveModel;
                if (authLevelViewModel3 != null) {
                    authJsbType = authLevelViewModel3.b;
                }
                if (authJsbType == AuthJsbType.AUTH_NORMAL) {
                    horizontalDialogWidth = authPageDialog3.getHorizontalDialogWidthNew();
                } else {
                    horizontalDialogWidth = authPageDialog3.getHorizontalDialogWidth();
                }
                iArr[0] = horizontalDialogWidth;
                ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(view2, "scrollX", iArr);
                objectAnimatorOfInt.setInterpolator(new InterpolatorC699100RNp(0.46f, 0.0f, 0.18f, 1.0f));
                objectAnimatorOfInt.setDuration(260L);
                objectAnimatorOfInt.start();
            }
        } else {
            if (aLambdaS141S0101000_42.i1 == 0 && (authLevelViewModel = ((AuthPageDialog) aLambdaS141S0101000_42.l0).authLeveModel) != null) {
                authLevelViewModel.yl1("aweme_auth_question_info_push_click", null, false);
            }
            AuthPageDialog authPageDialog4 = (AuthPageDialog) aLambdaS141S0101000_42.l0;
            if (!authPageDialog4.isHorizontal) {
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(authPageDialog4.getView(), "translationY", 0.0f);
                objectAnimatorOfFloat3.setInterpolator(new InterpolatorC699100RNp(0.46f, 0.0f, 0.18f, 1.0f));
                objectAnimatorOfFloat3.setDuration(260L);
                objectAnimatorOfFloat3.start();
            } else {
                ObjectAnimator objectAnimatorOfInt2 = ObjectAnimator.ofInt(authPageDialog4.getView(), "scrollX", 0);
                objectAnimatorOfInt2.setInterpolator(new InterpolatorC699100RNp(0.46f, 0.0f, 0.18f, 1.0f));
                objectAnimatorOfInt2.setDuration(260L);
                objectAnimatorOfInt2.start();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S0101000_42(int i, PoiOrderRateAdapter poiOrderRateAdapter, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = poiOrderRateAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S0101000_42(int i, AuthPageDialog authPageDialog, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = authPageDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S0101000_42(GuideAnimUtil.AnimType animType, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = animType;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS141S0101000_42(GoodListViewModel goodListViewModel, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = goodListViewModel;
        this.i1 = i;
    }
}
