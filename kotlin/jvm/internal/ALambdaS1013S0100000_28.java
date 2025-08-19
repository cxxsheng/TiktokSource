package kotlin.jvm.internal;

import X.AbstractC1320090kLc;
import X.C0QWN;
import X.C1314130kC0;
import X.C1320110kLe;
import X.C1332100kez;
import X.C1350040l7v;
import X.C13MB;
import X.C20139813kP;
import X.C20140813kZ;
import X.C8357038e;
import Y.ACallableS123S0200000_28;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.SeekBar;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.favorites.presenter.CollectActionPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hotspot.fop.FopBaseViewModel;
import com.ss.android.ugc.aweme.listen.v2.EntranceParam;
import com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer;
import com.ss.android.ugc.aweme.listen.v2.presenter.action.ListenAwemeFavouritePresenter;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.sharebutton.AddToCollectBtnBottomView;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterUIComponent;
import com.ss.ugc.aweme.AwemeAigcStruct;
import com.ss.ugc.aweme.MvInfo;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class ALambdaS1013S0100000_28 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1013S0100000_28(C1332100kez c1332100kez, int i) {
        super(3);
        this.$t = i;
        this.l0 = c1332100kez;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1013S0100000_28(FopBaseViewModel fopBaseViewModel, int i) {
        super(3);
        this.$t = i;
        this.l0 = fopBaseViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1013S0100000_28(ListenAwemeFavouritePresenter listenAwemeFavouritePresenter, int i) {
        super(3);
        this.$t = i;
        this.l0 = listenAwemeFavouritePresenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1013S0100000_28(Aweme aweme, int i) {
        super(3);
        this.$t = i;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1013S0100000_28(AddToCollectBtnBottomView addToCollectBtnBottomView, int i) {
        super(3);
        this.$t = i;
        this.l0 = addToCollectBtnBottomView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1013S0100000_28(InfiniFilterUIComponent infiniFilterUIComponent, int i) {
        super(3);
        this.$t = i;
        this.l0 = infiniFilterUIComponent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1013S0100000_28 aLambdaS1013S0100000_28, Object obj, Object obj2, Object obj3) {
        AbstractC1320090kLc node = (AbstractC1320090kLc) obj;
        Throwable e = (Throwable) obj2;
        int iIntValue = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(node, "node");
        Intrinsics.checkNotNullParameter(e, "e");
        C0QWN.LIZIZ(((FopBaseViewModel) aLambdaS1013S0100000_28.l0).f, Boolean.FALSE);
        FopBaseViewModel fopBaseViewModel = (FopBaseViewModel) aLambdaS1013S0100000_28.l0;
        fopBaseViewModel.g = false;
        C0QWN.LIZIZ(fopBaseViewModel.e, new C1320110kLe(node, e, iIntValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1013S0100000_28 aLambdaS1013S0100000_28, Object obj, Object obj2, Object obj3) {
        EventMapBuilder setAwemeDefaultMob = (EventMapBuilder) obj;
        ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(setAwemeDefaultMob, "$this$setAwemeDefaultMob");
        Intrinsics.checkNotNullParameter((Aweme) obj3, "<unused var>");
        setAwemeDefaultMob.appendParam("tab_name", ((AddToCollectBtnBottomView) aLambdaS1013S0100000_28.l0).q);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS1013S0100000_28 aLambdaS1013S0100000_28, Object obj, Object obj2, Object obj3) throws Resources.NotFoundException {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup container = (ViewGroup) obj;
        SeekBar seekBar = (SeekBar) obj2;
        ImageView imageView = (ImageView) obj3;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        int iX0 = ((InfiniFilterUIComponent) aLambdaS1013S0100000_28.l0).x0();
        ViewGroup.LayoutParams layoutParams = container.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.bottomMargin = iX0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(container, marginLayoutParams);
        }
        return new C1314130kC0(container, seekBar, imageView);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1013S0100000_28 aLambdaS1013S0100000_28, Object obj, Object obj2, Object obj3) {
        PoiStruct poiStruct = (PoiStruct) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        int iIntValue = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(poiStruct, "poiStruct");
        C1332100kez c1332100kez = (C1332100kez) aLambdaS1013S0100000_28.l0;
        if (c1332100kez.h == null) {
            CollectActionPresenter collectActionPresenter = new CollectActionPresenter();
            c1332100kez.h = collectActionPresenter;
            collectActionPresenter.LJJ(c1332100kez);
        }
        c1332100kez.j = zBooleanValue;
        c1332100kez.k = iIntValue;
        CollectActionPresenter collectActionPresenter2 = c1332100kez.h;
        if (collectActionPresenter2 != null) {
            collectActionPresenter2.sendRequest(4, poiStruct.poiId, Integer.valueOf(!c1332100kez.j ? 1 : 0));
        }
        Task.call(new ACallableS123S0200000_28(c1332100kez, poiStruct, 2), MobClickHelper.getExecutorService());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1013S0100000_28 aLambdaS1013S0100000_28, Object obj, Object obj2, Object obj3) {
        Integer numValueOf;
        EntranceParam entranceParam;
        EventMapBuilder setAwemeDefaultMob = (EventMapBuilder) obj;
        ((Boolean) obj2).booleanValue();
        Aweme aweme = (Aweme) obj3;
        Intrinsics.checkNotNullParameter(setAwemeDefaultMob, "$this$setAwemeDefaultMob");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        ListenAwemeFragmentVM listenAwemeFragmentVMU = ((ListenAwemeFavouritePresenter) aLambdaS1013S0100000_28.l0).U();
        if (listenAwemeFragmentVMU != null) {
            ListenAwemeFavouritePresenter listenAwemeFavouritePresenter = (ListenAwemeFavouritePresenter) aLambdaS1013S0100000_28.l0;
            setAwemeDefaultMob.appendParam("previous_page", listenAwemeFragmentVMU.a.a);
            C20140813kZ c20140813kZ = listenAwemeFavouritePresenter.b;
            String str = null;
            if (c20140813kZ != null) {
                numValueOf = Integer.valueOf(c20140813kZ.LIZ());
            } else {
                numValueOf = null;
            }
            setAwemeDefaultMob.appendParam("is_recommend", numValueOf);
            ListenAwemeFragmentVM listenAwemeFragmentVMU2 = listenAwemeFavouritePresenter.U();
            if (listenAwemeFragmentVMU2 != null && (entranceParam = listenAwemeFragmentVMU2.a) != null) {
                str = entranceParam.f10979m;
            }
            setAwemeDefaultMob.appendParam("model_name", str);
            setAwemeDefaultMob.appendParam("previous_method", listenAwemeFragmentVMU.a.b);
            setAwemeDefaultMob.appendParam((HashMap<? extends String, ? extends String>) C8357038e.LIZ(listenAwemeFragmentVMU.a));
            setAwemeDefaultMob.appendParam("is_background_mode", AppMonitor.INSTANCE.isAppBackground() ? 1 : 0);
            for (Map.Entry<String, Object> entry : C13MB.LIZ(AppContextManager.INSTANCE.getApplicationContext()).entrySet()) {
                setAwemeDefaultMob.appendParam(entry.getKey(), entry.getValue());
            }
            ListenAwemeNewPlayer listenAwemeNewPlayerX = listenAwemeFavouritePresenter.X();
            if (listenAwemeNewPlayerX != null) {
                C20139813kP.LIZJ(setAwemeDefaultMob, listenAwemeNewPlayerX);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS1013S0100000_28 aLambdaS1013S0100000_28, Object obj, Object obj2, Object obj3) {
        String str;
        String str2;
        Object next;
        JSONObject passThroughExtras = (JSONObject) obj3;
        Intrinsics.checkNotNullParameter((JSONObject) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((JSONObject) obj2, "<unused var>");
        Intrinsics.checkNotNullParameter(passThroughExtras, "passThroughExtras");
        C1350040l7v c1350040l7v = C1350040l7v.LIZ;
        Aweme aweme = (Aweme) aLambdaS1013S0100000_28.l0;
        c1350040l7v.getClass();
        String strLIZLLL = C1350040l7v.LIZLLL(aweme);
        Aweme aweme2 = (Aweme) aLambdaS1013S0100000_28.l0;
        Intrinsics.checkNotNullParameter(aweme2, "<this>");
        AwemeAigcStruct awemeAigcStruct = aweme2.aigcInfo;
        String str3 = null;
        if (awemeAigcStruct == null || (str = awemeAigcStruct.aigcStickerId) == null || StringsKt__StringsKt.isBlank(str)) {
            str = null;
        }
        Iterable iterableLIZJ = C1350040l7v.LIZJ((Aweme) aLambdaS1013S0100000_28.l0);
        if (iterableLIZJ != null) {
            Iterator it = iterableLIZJ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (!Intrinsics.areEqual(next, str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            str2 = (String) next;
        } else {
            str2 = null;
        }
        C1350040l7v c1350040l7v2 = C1350040l7v.LIZ;
        Aweme aweme3 = (Aweme) aLambdaS1013S0100000_28.l0;
        c1350040l7v2.getClass();
        MvInfo mvInfoLJ = C1350040l7v.LJ(aweme3);
        if (mvInfoLJ != null) {
            str3 = mvInfoLJ.id;
        }
        CommonUtilsKt.LJIL(passThroughExtras, "music_id", strLIZLLL);
        CommonUtilsKt.LJIL(passThroughExtras, "aigc_effect_id", str);
        CommonUtilsKt.LJIL(passThroughExtras, "effect_id", str2);
        CommonUtilsKt.LJIL(passThroughExtras, "template_id", str3);
        return Unit.INSTANCE;
    }
}
