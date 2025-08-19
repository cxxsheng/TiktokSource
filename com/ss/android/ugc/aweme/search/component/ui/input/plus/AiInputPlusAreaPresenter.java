package com.ss.android.ugc.aweme.search.component.ui.input.plus;

import X.C0L0L;
import X.C1182804dD;
import X.C1197360h9f;
import X.C1200360hEV;
import X.C1201500hGL;
import X.C1201590hGU;
import X.C1201670hGc;
import X.C1202650hIC;
import X.C1202670hIE;
import X.C1202790hIQ;
import X.C1218180hhF;
import X.C938603ev;
import X.InterfaceC1202820hIT;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.search.ai.EnterMobParams;
import com.ss.android.ugc.aweme.search.component.ui.event.Type;
import com.ss.android.ugc.aweme.search.component.ui.input.base.BaseAiInputPresenter;
import com.ss.android.ugc.aweme.search.component.ui.input.config.BaseAiInputConfig;
import com.ss.android.ugc.aweme.search.component.ui.input.panel.v2.SearchAIPanelAlbumV2;
import com.ss.android.ugc.aweme.search.component.ui.input.panel.v2.ShootExecutorV2;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes20.dex */
public final class AiInputPlusAreaPresenter extends BaseAiInputPresenter {
    public final BaseAiInputConfig i;
    public LinearLayout j;
    public List<? extends C0L0L> k;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        EventBusWrapper.unregister(this);
    }

    public AiInputPlusAreaPresenter(BaseAiInputConfig baseAiInputConfig) {
        this.i = baseAiInputConfig;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onShootConfirmEvent(C1202790hIQ event) {
        InterfaceC1202820hIT interfaceC1202820hIT;
        NextLiveData<C1201590hGU> nextLiveData;
        C1201670hGc c1201670hGc;
        MutableLiveData mutableLiveData;
        NextLiveData<Bitmap> nextLiveData2;
        InterfaceC1202820hIT interfaceC1202820hIT2;
        C1201670hGc c1201670hGc2;
        Intrinsics.checkNotNullParameter(event, "event");
        C1202670hIE c1202670hIEX = X();
        if (c1202670hIEX != null && (c1201670hGc2 = c1202670hIEX.a) != null) {
            c1201670hGc2.LJFF = event.LIZJ;
        }
        if (event.LIZLLL == null) {
            C1202650hIC c1202650hICZ = Z();
            if (c1202650hICZ != null && (interfaceC1202820hIT2 = c1202650hICZ.a) != null) {
                interfaceC1202820hIT2.r();
            }
            SoftReference<Bitmap> softReference = event.LIZIZ;
            if (softReference != null) {
                Bitmap bitmap = softReference.get();
                C1201500hGL c1201500hGLW = W();
                if (c1201500hGLW != null && (nextLiveData2 = c1201500hGLW.h) != null) {
                    nextLiveData2.setValue(bitmap);
                    return;
                }
                return;
            }
            C1201500hGL c1201500hGLW2 = W();
            if (c1201500hGLW2 == null || (mutableLiveData = c1201500hGLW2.h) == null) {
                return;
            }
            mutableLiveData.setValue(new SoftReference(C1218180hhF.LJII(Uri.parse(event.LIZ))).get());
            return;
        }
        C1202670hIE c1202670hIEX2 = X();
        if (c1202670hIEX2 != null && (c1201670hGc = c1202670hIEX2.a) != null) {
            c1201670hGc.LJ = "high_frequency_word";
        }
        C1200360hEV c1200360hEV = new C1200360hEV(event.LIZIZ, null);
        C1202650hIC c1202650hICZ2 = Z();
        if (c1202650hICZ2 != null && (nextLiveData = c1202650hICZ2.r) != null) {
            nextLiveData.setValue(new C1201590hGU(new C1197360h9f(event.LIZLLL, "ai_pic_text_search", Type.Image, null, null, c1200360hEV, null, null, false, null, false, null, 3800), false, false, 14));
        }
        C1202650hIC c1202650hICZ3 = Z();
        if (c1202650hICZ3 == null || (interfaceC1202820hIT = c1202650hICZ3.a) == null) {
            return;
        }
        interfaceC1202820hIT.LLIL(true);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) throws Resources.NotFoundException {
        NextLiveData<Boolean> nextLiveData;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        EnterMobParams enterMobParams;
        EventBusWrapper.register(this);
        final LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._k_res_0x7f0a060b);
        this.j = linearLayout;
        final EnterMobParams enterMobParams2 = null;
        if (linearLayout != null) {
            ArrayList arrayList = new ArrayList();
            FragmentActivity fragmentActivityActivity = getQContext().activity();
            AiInputPlusAreaPresenter$onBind$1$1$1 aiInputPlusAreaPresenter$onBind$1$1$1 = new AiInputPlusAreaPresenter$onBind$1$1$1(this);
            BaseAiInputConfig baseAiInputConfig = this.i;
            if (baseAiInputConfig != null) {
                enterMobParams = baseAiInputConfig.getEnterMobParams();
            } else {
                enterMobParams = null;
            }
            arrayList.add(new SearchAIPanelAlbumV2(linearLayout, fragmentActivityActivity, aiInputPlusAreaPresenter$onBind$1$1$1, enterMobParams));
            final FragmentActivity fragmentActivityActivity2 = getQContext().activity();
            final ShootExecutorV2 shootExecutorV2 = new ShootExecutorV2(QPresenterKt.getActivity(this));
            BaseAiInputConfig baseAiInputConfig2 = this.i;
            if (baseAiInputConfig2 != null) {
                enterMobParams2 = baseAiInputConfig2.getEnterMobParams();
            }
            arrayList.add(new C0L0L(linearLayout, fragmentActivityActivity2, shootExecutorV2, enterMobParams2) { // from class: X.0KKN
                public final ShootExecutorV2 LIZLLL;

                @Override // X.C0L0L
                public final void LIZ() {
                    ShootExecutorV2 shootExecutorV22 = this.LIZLLL;
                    if (shootExecutorV22 != null) {
                        shootExecutorV22.LIZ();
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(linearLayout, fragmentActivityActivity2, new C0L0M(R.drawable.__res_0x7f0825e7, R.string.__res_0x7f117835, "shoot", enterMobParams2));
                    Intrinsics.checkNotNullParameter(linearLayout, "panelView");
                    Intrinsics.checkNotNullParameter(fragmentActivityActivity2, "activity");
                    this.LIZLLL = shootExecutorV2;
                }
            });
            this.k = arrayList;
        }
        int screenWidth = ((UIUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext()) - (QPresenterKt.getActivity(this).getResources().getDimensionPixelSize(R.dimen.__res_0x7f0709dd) * 2)) - (QPresenterKt.getActivity(this).getResources().getDimensionPixelSize(R.dimen.__res_0x7f0709dc) * 4)) / 3;
        if (screenWidth < C938603ev.LIZ(8)) {
            screenWidth = QPresenterKt.getActivity(this).getResources().getDimensionPixelSize(R.dimen.__res_0x7f0709db);
        }
        List<? extends C0L0L> list = this.k;
        if (list != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C0L0L c0l0l = (C0L0L) obj;
                if (i % 4 > 0) {
                    ViewGroup.LayoutParams layoutParams = c0l0l.LIZJ.getLayoutParams();
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginLayoutParams.leftMargin = screenWidth;
                    }
                }
                LinearLayout linearLayout2 = this.j;
                if (linearLayout2 != null) {
                    linearLayout2.addView(c0l0l.LIZJ);
                }
                i = i2;
            }
        }
        C1202650hIC c1202650hICZ = Z();
        if (c1202650hICZ != null && (nextLiveData = c1202650hICZ.g) != null) {
            nextLiveData.observe(getQContext().lifecycleOwner(), new C1182804dD(new ALambdaS910S0100000_26(this, 485)));
        }
    }
}
