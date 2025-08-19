package kotlin.jvm.internal;

import X.C1544500qBZ;
import X.C19HS;
import X.C19SJ;
import X.C21292118Ea;
import X.C21292218Eb;
import X.C21576119Pg;
import X.C21585319Su;
import X.C21585419Sv;
import X.C301140BkT;
import android.content.Context;
import com.bytedance.android.ad.security.adlp.res.AdLpSecResourceProxy;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IALogDepend;
import com.bytedance.ies.fluent2.cache.ChangeEvent;
import com.bytedance.ies.ugc.aweme.novelapi.flavorpaas_adapt.NovelDefaultFlavorService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.ui.FlippableViewPager;
import com.ss.android.ugc.aweme.familiar.multitab.ui.FamiliarFragment;
import com.ss.android.ugc.aweme.feed.chapter.ChapterListDialogFragment;
import com.ss.android.ugc.aweme.feed.chapter.ChapterRecommendListDialogFragment;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.widget.CollectionSuccessSnackBarManager;
import com.ss.ugc.aweme.ChapterInfo;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class ALambdaS620S0200000_44 extends Lambda implements Function2 {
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
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS620S0200000_44(C21576119Pg c21576119Pg, Context context, int i) {
        super(2);
        this.$t = i;
        this.l1 = c21576119Pg;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS620S0200000_44(Function2 function2, Function2<? super Boolean, ? super Throwable, Unit> function22, C21292118Ea c21292118Ea) {
        super(2);
        this.$t = c21292118Ea;
        this.l1 = function2;
        this.l0 = function22;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS620S0200000_44(Function2 function2, Function2<? super List<? extends ChangeEvent<Item>>, Object, Boolean> function22, Function1<? super Item, Boolean> function1) {
        super(2);
        this.$t = function1;
        this.l0 = function2;
        this.l1 = function22;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS620S0200000_44 aLambdaS620S0200000_44, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        if (((FlippableViewPager) aLambdaS620S0200000_44.l0).getCurrentItem() == iIntValue) {
            FamiliarFragment.FV((FamiliarFragment) aLambdaS620S0200000_44.l1, iIntValue, zBooleanValue, true, 8);
        } else {
            FamiliarFragment familiarFragment = (FamiliarFragment) aLambdaS620S0200000_44.l1;
            familiarFragment.g = "click";
            FamiliarFragment.FV(familiarFragment, iIntValue, zBooleanValue, false, 8);
        }
        CollectionSuccessSnackBarManager.a.LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS620S0200000_44 aLambdaS620S0200000_44, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        if (zBooleanValue) {
            ((ChapterListDialogFragment) aLambdaS620S0200000_44.l1).updateDialogShowStatus(ProfileManager.VERSION);
            ((ChapterListDialogFragment) aLambdaS620S0200000_44.l1).updateServerChapterDirectlySuccess((List) aLambdaS620S0200000_44.l0);
            ((ChapterListDialogFragment) aLambdaS620S0200000_44.l1).hideBottomAutoApplyContainer();
        } else {
            ((ChapterListDialogFragment) aLambdaS620S0200000_44.l1).updateServerChapterDirectlyFail(iIntValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS620S0200000_44 aLambdaS620S0200000_44, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        if (zBooleanValue) {
            ((ChapterRecommendListDialogFragment) aLambdaS620S0200000_44.l1).updateServerChapterDirectlySuccess((List) aLambdaS620S0200000_44.l0);
        } else {
            ((ChapterRecommendListDialogFragment) aLambdaS620S0200000_44.l1).updateServerChapterDirectlyFail(iIntValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS620S0200000_44 aLambdaS620S0200000_44, Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        ((MensaContext) aLambdaS620S0200000_44.l0).getMParams().LJJLIIIIJ = fFloatValue;
        ((MensaContext) aLambdaS620S0200000_44.l0).getMParams().LJJLIIIJ = fFloatValue2;
        ((C19SJ) aLambdaS620S0200000_44.l1).LIZ(C21585319Su.LIZIZ, (MensaContext) aLambdaS620S0200000_44.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS620S0200000_44 aLambdaS620S0200000_44, Object obj, Object obj2) {
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        ((MensaContext) aLambdaS620S0200000_44.l0).getMParams().LJJLIIIIJ = fFloatValue;
        ((MensaContext) aLambdaS620S0200000_44.l0).getMParams().LJJLIIIJ = fFloatValue2;
        ((C19SJ) aLambdaS620S0200000_44.l1).LIZ(C21585419Sv.LIZIZ, (MensaContext) aLambdaS620S0200000_44.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS620S0200000_44(MensaContext mensaContext, C19SJ c19sj, int i) {
        super(2);
        this.$t = i;
        this.l0 = mensaContext;
        this.l1 = c19sj;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS620S0200000_44 aLambdaS620S0200000_44, Object obj, Object obj2) {
        boolean z;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        float fFloatValue = ((Number) obj2).floatValue();
        Function2 function2 = (Function2) aLambdaS620S0200000_44.l0;
        if (!zBooleanValue && !((AdLpSecResourceProxy) aLambdaS620S0200000_44.l1).LJIILJJIL()) {
            z = false;
        } else {
            z = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("porn_inspect", Float.valueOf(fFloatValue));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ad.sec.adlp.res28.AdLpSecResourceProxy$shouldStoreBase64Res$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            String message = th.getMessage();
            IALogDepend iALogDepend = C1544500qBZ.LJIIJJI;
            if (iALogDepend != null) {
                iALogDepend.e("AdLpSecResourceProxy", message, th);
            }
        }
        function2.invoke(boolValueOf, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("inspect_score", jSONObject)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS620S0200000_44 aLambdaS620S0200000_44, Object obj, Object obj2) {
        boolean z;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        float fFloatValue = ((Number) obj2).floatValue();
        Function2 function2 = (Function2) aLambdaS620S0200000_44.l0;
        if (!zBooleanValue && !((AdLpSecResourceProxy) aLambdaS620S0200000_44.l1).LJIILJJIL()) {
            z = false;
        } else {
            z = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("porn_inspect", Float.valueOf(fFloatValue));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ad.sec.adlp.res28.AdLpSecResourceProxy$shouldStoreRequestRes$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            String message = th.getMessage();
            IALogDepend iALogDepend = C1544500qBZ.LJIIJJI;
            if (iALogDepend != null) {
                iALogDepend.e("AdLpSecResourceProxy", message, th);
            }
        }
        function2.invoke(boolValueOf, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("inspect_score", jSONObject)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS620S0200000_44 aLambdaS620S0200000_44, Object obj, Object obj2) {
        List events = (List) obj;
        Intrinsics.checkNotNullParameter(events, "events");
        Function2 function2 = (Function2) aLambdaS620S0200000_44.l0;
        boolean z = false;
        if (function2 == null || ((Boolean) function2.invoke(events, obj2)).booleanValue()) {
            Function1 function1 = (Function1) aLambdaS620S0200000_44.l1;
            if ((events instanceof Collection) && events.isEmpty()) {
                z = true;
            } else {
                Iterator it = events.iterator();
                loop0: while (it.hasNext()) {
                    Collection collection = ((ChangeEvent) it.next()).LIZJ;
                    if (!(collection instanceof Collection) || !collection.isEmpty()) {
                        Iterator it2 = collection.iterator();
                        while (it2.hasNext()) {
                            if (!((Boolean) function1.invoke(it2.next())).booleanValue()) {
                                break loop0;
                            }
                        }
                    }
                }
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS620S0200000_44 aLambdaS620S0200000_44, Object obj, Object obj2) {
        String message;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        Throwable th = (Throwable) obj2;
        ((Function2) aLambdaS620S0200000_44.l1).invoke(Boolean.valueOf(zBooleanValue), th);
        if (!zBooleanValue) {
            C21292118Ea c21292118Ea = (C21292118Ea) aLambdaS620S0200000_44.l0;
            c21292118Ea.LIZLLL = false;
            if (th == null || (message = th.getMessage()) == null) {
                message = "";
            }
            c21292118Ea.LJ = message;
            C21292218Eb.LIZ((C21292118Ea) aLambdaS620S0200000_44.l0);
        }
        String value = NovelDefaultFlavorService.LIZ.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load ");
        sb.append(zBooleanValue);
        ALog.i(value, StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS620S0200000_44(FlippableViewPager flippableViewPager, FamiliarFragment familiarFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = flippableViewPager;
        this.l1 = familiarFragment;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS620S0200000_44 aLambdaS620S0200000_44, Object obj, Object obj2) throws JSONException {
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        ((C21576119Pg) aLambdaS620S0200000_44.l1).LJII++;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C21576119Pg c21576119Pg = (C21576119Pg) aLambdaS620S0200000_44.l1;
        C19HS.LIZJ("oc_rn_updateview", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("schema", c21576119Pg.LJFF), TuplesKt.to("width", Integer.valueOf(iIntValue)), TuplesKt.to("height", Integer.valueOf(iIntValue2)), TuplesKt.to("duration", Long.valueOf(jCurrentTimeMillis - c21576119Pg.LJI)), TuplesKt.to("count", Integer.valueOf(c21576119Pg.LJII))));
        BdpLogger.w("OneCardLynxView", "relayout task is running");
        int iPx2dip = UIUtils.px2dip((Context) aLambdaS620S0200000_44.l0, iIntValue2);
        HashMap map = new HashMap();
        map.put("eventName", "reloadOneCardView");
        map.put("height", Integer.valueOf(iPx2dip));
        ((C21576119Pg) aLambdaS620S0200000_44.l1).LJIIIZ.LIZ.LIZ(new C301140BkT("notification", map));
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS620S0200000_44(ChapterListDialogFragment chapterListDialogFragment, ChapterListDialogFragment chapterListDialogFragment2, List<? extends ChapterInfo> list) {
        super(2);
        this.$t = list;
        this.l1 = chapterListDialogFragment;
        this.l0 = chapterListDialogFragment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS620S0200000_44(AdLpSecResourceProxy adLpSecResourceProxy, Function2 function2, int i) {
        super(2);
        this.$t = i;
        this.l1 = adLpSecResourceProxy;
        this.l0 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS620S0200000_44(ChapterRecommendListDialogFragment chapterRecommendListDialogFragment, ChapterRecommendListDialogFragment chapterRecommendListDialogFragment2, List<? extends ChapterInfo> list) {
        super(2);
        this.$t = list;
        this.l1 = chapterRecommendListDialogFragment;
        this.l0 = chapterRecommendListDialogFragment2;
    }
}
