package com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard;

import X.AbstractC1673650tXs;
import X.C1353780lDx;
import X.C1353800lDz;
import X.C146D;
import X.C1542080q7f;
import X.C1566270qkg;
import X.C1567730qn2;
import X.C1567820qnB;
import X.C1569150qpK;
import X.C1572910qvO;
import X.C1573140qvl;
import X.C1573160qvn;
import X.C1573200qvr;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C191Z;
import X.C951690alQ;
import X.InterfaceC1673490tXc;
import X.InterfaceC21510018zv;
import Y.AObjectS166S0100000_29;
import Y.AObjectS168S0100000_31;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.android.loki_api.component.IComponentView;
import com.bytedance.ies.android.loki_api.event.ILokiBus;
import com.bytedance.ies.android.loki_api.model.LokiComponentData;
import com.bytedance.ies.android.loki_api.model.LokiLayoutParams;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.commercialize.feed.lynxcard.AdLynxCardManager;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.commercialize.utils.FollowModelHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public abstract class BaseMixCardMigratorController extends AbstractC1673650tXs {
    public final Lazy A;
    public final Lazy B;
    public final Lazy C;
    public final Lazy D;
    public final Lazy E;
    public C1573200qvr F;
    public C1353800lDz G;
    public C1353780lDx H;
    public C1573160qvn I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f9167J;
    public final Lazy K;
    public final Lazy L;
    public final AObjectS166S0100000_29 M;
    public final AObjectS168S0100000_31 N;

    /* renamed from: O, reason: collision with root package name */
    public final AObjectS168S0100000_31 f9168O;
    public final AObjectS168S0100000_31 P;
    public final AObjectS168S0100000_31 Q;
    public final AObjectS166S0100000_29 R;
    public final Lazy y;
    public final Lazy z;

    @Override // X.AbstractC1673700tXx
    public final boolean LJJLIIIJJIZ(InterfaceC21510018zv lokiComponent) {
        Intrinsics.checkNotNullParameter(lokiComponent, "lokiComponent");
        return true;
    }

    public void LJJLIIIJLLLLLLLZ(JSONObject params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    public abstract String LJJLJ();

    public abstract LokiLayoutParams LJJZZI();

    public abstract Integer LJJZZIII();

    public abstract C1566270qkg LJLIIIL();

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public void LJJJJJL() {
        EventBusWrapper.register(this);
    }

    public final C1566270qkg LJJLIIJ() {
        return (C1566270qkg) this.B.getValue();
    }

    public final Aweme LJJLIL() {
        return (Aweme) this.z.getValue();
    }

    public int LJJLJLI() {
        int iLIZIZ;
        View view = (View) this.y.getValue();
        if (view != null) {
            iLIZIZ = view.getHeight();
        } else {
            List<String> list = C1542080q7f.LIZ;
            iLIZIZ = C1542080q7f.LIZIZ(this.a.getContext());
        }
        return UIUtils.px2dip(this.a.getContext(), iLIZIZ);
    }

    public int LJJLL() {
        int iLIZJ;
        View view = (View) this.y.getValue();
        if (view != null) {
            iLIZJ = view.getWidth();
        } else {
            List<String> list = C1542080q7f.LIZ;
            iLIZJ = C1542080q7f.LIZJ(this.a.getContext());
        }
        return UIUtils.px2dip(this.a.getContext(), iLIZJ);
    }

    public final boolean LJL() {
        InterfaceC21510018zv interfaceC21510018zvLIZLLL;
        IComponentView iComponentViewLJIIJ;
        View viewRealView;
        C191Z c191zLIZIZ = this.x.LIZIZ();
        if (c191zLIZIZ == null || (interfaceC21510018zvLIZLLL = c191zLIZIZ.LIZLLL(LJJLJ())) == null || (iComponentViewLJIIJ = interfaceC21510018zvLIZLLL.LJIIJ()) == null || (viewRealView = iComponentViewLJIIJ.realView()) == null || viewRealView.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0054  */
    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJJJJLI() {
        /*
            r7 = this;
            boolean r0 = r7.LJL()
            if (r0 == 0) goto L4e
            java.lang.String r1 = r7.LJJLJ()
            java.lang.String r0 = "AD_CNY_PENDANT_LOKI"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L4e
            kotlin.Lazy r0 = r7.A
            java.lang.Object r5 = r0.getValue()
            X.0qkZ r5 = (X.C1566200qkZ) r5
            X.0qkg r4 = r7.LJJLIIJ()
            r0 = 1
            kotlin.Pair[] r6 = new kotlin.Pair[r0]
            com.ss.android.ugc.aweme.ad.base.lifecycle.player.AdFeedPlayerVM r1 = r7.d
            r3 = 0
            if (r1 == 0) goto L54
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r7.LJJLIL()
            if (r0 == 0) goto L52
            java.lang.String r0 = r0.getAid()
        L30:
            X.0tZk r0 = r1.Zk1(r0)
            if (r0 == 0) goto L54
            long r1 = r0.LIZJ
            int r0 = (int) r1
        L39:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "show_time"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            r6[r3] = r0
            java.util.Map r1 = kotlin.collections.MapsKt.mutableMapOf(r6)
            java.lang.String r0 = "othershow_over"
            X.C1566200qkZ.LIZ(r5, r4, r0, r1)
        L4e:
            com.ss.android.ugc.aweme.utils.EventBusWrapper.unregister(r7)
            return
        L52:
            r0 = 0
            goto L30
        L54:
            r0 = 0
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.BaseMixCardMigratorController.LJJJJLI():void");
    }

    public final int LJJLIIIJLJLI() {
        int height;
        AwemeRawAd awemeRawAdLIZIZ;
        View view = (View) this.E.getValue();
        if (view != null) {
            height = view.getHeight();
        } else {
            height = 0;
        }
        float fFloatValue = height + ((Number) this.C.getValue()).floatValue();
        Aweme aweme = this.a.getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getIndicatorData() != null) {
            fFloatValue -= ((Number) this.D.getValue()).floatValue();
        }
        return (int) fFloatValue;
    }

    public final List<String> LJJZ() {
        AdLynxContainerModel adLynxContainerModel;
        C1566270qkg c1566270qkgLJJLIIJ = LJJLIIJ();
        if (c1566270qkgLJJLIIJ != null && (adLynxContainerModel = c1566270qkgLJJLIIJ.LJI) != null) {
            Gson gson = GsonUtil.getGson();
            if (gson == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            String[] strArr = new String[1];
            LokiComponentData lokiComponentData = new LokiComponentData();
            lokiComponentData.setComponentId(LJJLJ());
            lokiComponentData.setLayout(LJJZZI());
            lokiComponentData.setTemplateUrl(adLynxContainerModel.getTemplateUrl());
            HashMap map = new HashMap();
            Integer fontScaleType = adLynxContainerModel.getFontScaleType();
            if (fontScaleType != null && fontScaleType.intValue() == 1) {
                map.put("font_scale_type", 1);
            }
            Integer numLJJZZIII = LJJZZIII();
            if (numLJJZZIII != null) {
                map.put("valid_show_seconds", Integer.valueOf(numLJJZZIII.intValue()));
            }
            lokiComponentData.setHostData(map);
            strArr[0] = GsonProtectorUtils.toJson(gson, lokiComponentData);
            return CollectionsKt__CollectionsKt.mutableListOf(strArr);
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public void LJJJJL() {
        C1673830tYA<C1573140qvl> c1673830tYA;
        C1673830tYA<Integer> c1673830tYA2;
        QArchLiveData<Boolean> qArchLiveData;
        C1673830tYA<C1573140qvl> c1673830tYA3;
        QArchLiveData<Pair<String, Object>> qArchLiveData2;
        QArchLiveData<Pair<String, Object>> qArchLiveData3;
        C1673830tYA<Integer> c1673830tYA4;
        QArchLiveData<Boolean> qArchLiveData4;
        C1572910qvO c1572910qvO = (C1572910qvO) this.L.getValue();
        if (c1572910qvO != null) {
            c1572910qvO.o.removeObserver(this.N);
            c1572910qvO.h.removeObserver(this.M);
            c1572910qvO.x.removeObserver(this.Q);
            c1572910qvO.y.removeObserver(this.R);
        }
        C1567820qnB c1567820qnB = (C1567820qnB) this.f9167J.getValue();
        if (c1567820qnB != null) {
            c1567820qnB.a.removeObserver(this.f9168O);
            c1567820qnB.e.removeObserver(this.P);
        }
        C1353780lDx c1353780lDx = this.H;
        if (c1353780lDx != null) {
            C1572910qvO c1572910qvO2 = c1353780lDx.LIZIZ;
            if (c1572910qvO2 != null && (qArchLiveData4 = c1572910qvO2.B) != null) {
                qArchLiveData4.removeObserver(c1353780lDx.LIZJ);
            }
            C1673740tY1 c1673740tY1 = c1353780lDx.LIZ;
            if (c1673740tY1 != null && (c1673830tYA4 = c1673740tY1.f3616m) != null) {
                c1673830tYA4.removeObserver(c1353780lDx.LIZLLL);
            }
        }
        C1573160qvn c1573160qvn = this.I;
        if (c1573160qvn != null) {
            C1572910qvO c1572910qvO3 = c1573160qvn.LIZLLL;
            if (c1572910qvO3 != null && (qArchLiveData3 = c1572910qvO3.i) != null) {
                qArchLiveData3.removeObserver(c1573160qvn.LJFF);
            }
            C1572910qvO c1572910qvO4 = c1573160qvn.LIZLLL;
            if (c1572910qvO4 != null && (qArchLiveData2 = c1572910qvO4.j) != null) {
                qArchLiveData2.removeObserver(c1573160qvn.LJI);
            }
            C1567820qnB c1567820qnB2 = c1573160qvn.LJ;
            if (c1567820qnB2 != null && (c1673830tYA3 = c1567820qnB2.f) != null) {
                c1673830tYA3.removeObserver(c1573160qvn.LJII);
            }
        }
        C1353800lDz c1353800lDz = this.G;
        if (c1353800lDz != null) {
            C1572910qvO c1572910qvO5 = c1353800lDz.LIZ;
            if (c1572910qvO5 != null && (qArchLiveData = c1572910qvO5.B) != null) {
                qArchLiveData.removeObserver(c1353800lDz.LIZJ);
            }
            C1673740tY1 c1673740tY12 = c1353800lDz.LIZIZ;
            if (c1673740tY12 != null && (c1673830tYA2 = c1673740tY12.f3616m) != null) {
                c1673830tYA2.removeObserver(c1353800lDz.LIZLLL);
            }
            C1567820qnB c1567820qnB3 = c1353800lDz.LJFF;
            if (c1567820qnB3 != null && (c1673830tYA = c1567820qnB3.d) != null) {
                c1673830tYA.removeObserver(c1353800lDz.LJ);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v46, types: [X.0qvr] */
    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public void LJJIJLIJ() {
        C1673830tYA<C1573140qvl> c1673830tYA;
        QArchLiveData<Pair<String, Object>> qArchLiveData;
        QArchLiveData<Pair<String, Object>> qArchLiveData2;
        C1572910qvO c1572910qvO;
        C1673740tY1 c1673740tY1;
        C1673830tYA<C1573140qvl> c1673830tYA2;
        C1673830tYA<Integer> c1673830tYA3;
        QArchLiveData<Boolean> qArchLiveData3;
        C1572910qvO c1572910qvO2;
        C1673740tY1 c1673740tY12;
        C1673830tYA<Integer> c1673830tYA4;
        QArchLiveData<Boolean> qArchLiveData4;
        AdLynxContainerModel adLynxContainerModel;
        AdLynxContainerModel adLynxContainerModel2;
        C1566270qkg c1566270qkgLJJLIIJ;
        AwemeRawAd awemeRawAd;
        AwemeSplashInfo splashInfo;
        C1566270qkg c1566270qkgLJJLIIJ2;
        AwemeRawAd awemeRawAd2;
        AwemeSplashInfo splashInfo2;
        AwemeSplashInfo.NewStyleInfo newStyleInfo;
        AdLynxContainerModel adLynxContainerModel3;
        C1566270qkg c1566270qkgLJJLIIJ3 = LJJLIIJ();
        if (c1566270qkgLJJLIIJ3 != null && (adLynxContainerModel3 = c1566270qkgLJJLIIJ3.LJI) != null && adLynxContainerModel3.getSceneType() == 3) {
            LJJLIIJ();
            this.F = new Object() { // from class: X.0qvr
            };
        }
        C1566270qkg c1566270qkgLJJLIIJ4 = LJJLIIJ();
        if (c1566270qkgLJJLIIJ4 != null && c1566270qkgLJJLIIJ4.LJI != null && (c1566270qkgLJJLIIJ2 = LJJLIIJ()) != null && (awemeRawAd2 = c1566270qkgLJJLIIJ2.LJIIJ) != null && (splashInfo2 = awemeRawAd2.getSplashInfo()) != null && (newStyleInfo = splashInfo2.getNewStyleInfo()) != null && newStyleInfo.isGoodsCardStyle()) {
            this.G = new C1353800lDz();
        }
        C1566270qkg c1566270qkgLJJLIIJ5 = LJJLIIJ();
        if (c1566270qkgLJJLIIJ5 != null && (adLynxContainerModel2 = c1566270qkgLJJLIIJ5.LJI) != null && adLynxContainerModel2.getLynxType() == 23 && adLynxContainerModel2.getSceneType() == 3 && (c1566270qkgLJJLIIJ = LJJLIIJ()) != null && (awemeRawAd = c1566270qkgLJJLIIJ.LJIIJ) != null && (splashInfo = awemeRawAd.getSplashInfo()) != null && splashInfo.isPendant) {
            this.H = new C1353780lDx();
        }
        C1566270qkg c1566270qkgLJJLIIJ6 = LJJLIIJ();
        if (c1566270qkgLJJLIIJ6 != null && (adLynxContainerModel = c1566270qkgLJJLIIJ6.LJI) != null && adLynxContainerModel.getLynxType() == 15) {
            this.I = new C1573160qvn(this.a.getFragment(), new BaseMixCardMigratorController$initCNYPendantDepend$1(this), new BaseMixCardMigratorController$initCNYPendantDepend$2(this));
        }
        Fragment fragment = this.a.getFragment();
        if (fragment != null) {
            C1572910qvO c1572910qvO3 = (C1572910qvO) this.L.getValue();
            if (c1572910qvO3 != null) {
                c1572910qvO3.o.observe(fragment, this.N, false);
                c1572910qvO3.h.observe(fragment, this.M);
                c1572910qvO3.x.observe(fragment, this.Q);
                c1572910qvO3.y.observe(fragment, this.R);
            }
            C1567820qnB c1567820qnB = (C1567820qnB) this.f9167J.getValue();
            if (c1567820qnB != null) {
                c1567820qnB.a.observe(fragment, this.f9168O, false);
                c1567820qnB.e.observe(fragment, this.P, false);
            }
            C1353780lDx c1353780lDx = this.H;
            C1572910qvO c1572910qvO4 = null;
            if (c1353780lDx != null) {
                ViewModelProvider viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true);
                if (viewModelProviderLIZ != null) {
                    c1572910qvO2 = (C1572910qvO) viewModelProviderLIZ.get(C1572910qvO.class);
                } else {
                    c1572910qvO2 = null;
                }
                c1353780lDx.LIZIZ = c1572910qvO2;
                if (c1572910qvO2 != null && (qArchLiveData4 = c1572910qvO2.B) != null) {
                    qArchLiveData4.observe(fragment, c1353780lDx.LIZJ);
                }
                ViewModelProvider viewModelProviderLIZ2 = C951690alQ.LIZ(fragment, null, true);
                if (viewModelProviderLIZ2 != null) {
                    c1673740tY12 = (C1673740tY1) viewModelProviderLIZ2.get(C1673740tY1.class);
                } else {
                    c1673740tY12 = null;
                }
                c1353780lDx.LIZ = c1673740tY12;
                if (c1673740tY12 != null && (c1673830tYA4 = c1673740tY12.f3616m) != null) {
                    c1673830tYA4.observe(fragment, c1353780lDx.LIZLLL, false);
                }
            }
            C1353800lDz c1353800lDz = this.G;
            if (c1353800lDz != null) {
                ViewModelProvider viewModelProviderLIZ3 = C951690alQ.LIZ(fragment, null, true);
                if (viewModelProviderLIZ3 != null) {
                    c1572910qvO = (C1572910qvO) viewModelProviderLIZ3.get(C1572910qvO.class);
                } else {
                    c1572910qvO = null;
                }
                c1353800lDz.LIZ = c1572910qvO;
                if (c1572910qvO != null && (qArchLiveData3 = c1572910qvO.B) != null) {
                    qArchLiveData3.observe(fragment, c1353800lDz.LIZJ);
                }
                ViewModelProvider viewModelProviderLIZ4 = C951690alQ.LIZ(fragment, null, true);
                if (viewModelProviderLIZ4 != null) {
                    c1673740tY1 = (C1673740tY1) viewModelProviderLIZ4.get(C1673740tY1.class);
                } else {
                    c1673740tY1 = null;
                }
                c1353800lDz.LIZIZ = c1673740tY1;
                if (c1673740tY1 != null && (c1673830tYA3 = c1673740tY1.f3616m) != null) {
                    c1673830tYA3.observe(fragment, c1353800lDz.LIZLLL, false);
                }
                Set<String> set = C1567820qnB.g;
                C1567820qnB c1567820qnBLIZ = C1567730qn2.LIZ(fragment);
                c1353800lDz.LJFF = c1567820qnBLIZ;
                if (c1567820qnBLIZ != null && (c1673830tYA2 = c1567820qnBLIZ.d) != null) {
                    c1673830tYA2.observe(fragment, c1353800lDz.LJ, false);
                }
            }
            C1573160qvn c1573160qvn = this.I;
            if (c1573160qvn != null) {
                ViewModelProvider viewModelProviderLIZ5 = C951690alQ.LIZ(fragment, null, true);
                if (viewModelProviderLIZ5 != null) {
                    c1572910qvO4 = (C1572910qvO) viewModelProviderLIZ5.get(C1572910qvO.class);
                }
                c1573160qvn.LIZLLL = c1572910qvO4;
                Set<String> set2 = C1567820qnB.g;
                c1573160qvn.LJ = C1567730qn2.LIZ(fragment);
                C1572910qvO c1572910qvO5 = c1573160qvn.LIZLLL;
                if (c1572910qvO5 != null && (qArchLiveData2 = c1572910qvO5.i) != null) {
                    qArchLiveData2.observe(fragment, c1573160qvn.LJFF);
                }
                C1572910qvO c1572910qvO6 = c1573160qvn.LIZLLL;
                if (c1572910qvO6 != null && (qArchLiveData = c1572910qvO6.j) != null) {
                    qArchLiveData.observe(fragment, c1573160qvn.LJI);
                }
                C1567820qnB c1567820qnB2 = c1573160qvn.LJ;
                if (c1567820qnB2 != null && (c1673830tYA = c1567820qnB2.f) != null) {
                    c1673830tYA.observe(fragment, c1573160qvn.LJII, false);
                }
            }
        }
    }

    @Subscribe
    public final void followStatusChange(FollowStatus status) throws JSONException {
        Intrinsics.checkNotNullParameter(status, "status");
        Lazy lazy = FollowModelHelper.LIZ;
        String secUserId = status.getSecUserId();
        Intrinsics.checkNotNullExpressionValue(secUserId, "getSecUserId(...)");
        FollowModelHelper.LIZIZ(status.getFollowStatus(), secUserId);
        int followStatus = status.getFollowStatus();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("follow_status", followStatus);
        LJLI("videoFollowStatusUpdate", jSONObject);
    }

    public void LJJLIIIJL(C1573140qvl jsbEvent) {
        C1569150qpK c1569150qpK;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(jsbEvent, "jsbEvent");
        Object obj = jsbEvent.LIZ;
        if (!(obj instanceof C1569150qpK) || (c1569150qpK = (C1569150qpK) obj) == null || (aweme = this.a.getAweme()) == null) {
            return;
        }
        AdLynxCardManager.LIZ.LJIIJ(c1569150qpK, aweme, this.a.getContext(), AdOpenUtilsService.LIZ().LJJIJL(this.a.getRootView(), aweme, c1569150qpK.LJII()), this.a.LIZLLL(), this.a.LJ());
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x019a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLIIL(X.C1572950qvS r11) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.BaseMixCardMigratorController.LJLIIL(X.0qvS):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01a7  */
    @Override // X.AbstractC1673700tXx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJL(java.util.HashMap<java.lang.String, java.lang.Object> r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 541
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.feed.loki.controller.migrator.mixcard.BaseMixCardMigratorController.LJJL(java.util.HashMap):void");
    }

    public final void LJLI(String eventName, Object obj) {
        ILokiBus iLokiBusLIZ;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C191Z c191zLIZIZ = this.x.LIZIZ();
        if (c191zLIZIZ != null && (iLokiBusLIZ = c191zLIZIZ.LIZ()) != null) {
            if (obj instanceof JSONObject) {
                jSONObject = (JSONObject) obj;
            } else {
                jSONObject = null;
            }
            iLokiBusLIZ.LJ(eventName, jSONObject);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseMixCardMigratorController(C146D provider, InterfaceC1673490tXc lokiProvider) {
        super(provider, lokiProvider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(lokiProvider, "lokiProvider");
        this.y = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(provider, 321));
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(provider, 325));
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(provider, 323));
        this.B = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 322));
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.C = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS853S0100000_22(provider, 632));
        this.D = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS852S0100000_21(provider, 139));
        this.E = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS862S0100000_31(provider, 327));
        this.f9167J = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(provider, 324));
        this.K = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(provider, 326));
        this.L = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(provider, 328));
        this.M = new AObjectS166S0100000_29(this, 98);
        this.N = new AObjectS168S0100000_31(this, 54);
        this.f9168O = new AObjectS168S0100000_31(this, 52);
        this.P = new AObjectS168S0100000_31(this, 55);
        this.Q = new AObjectS168S0100000_31(this, 53);
        this.R = new AObjectS166S0100000_29(this, 99);
    }
}
