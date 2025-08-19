package kotlin.jvm.internal;

import X.C12M5;
import X.C2555409t7;
import X.C264810AJg;
import X.C268820AYr;
import X.C268840AYt;
import X.C268930AZc;
import X.C652010Pb2;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.live.ktv.common.model.api.GetAtmosphereVideoResponse;
import com.bytedance.android.live.openplatform.impl.miniappanchor.explaincardsetting.TextPosterHelper;
import com.bytedance.android.livesdk.ktvimpl.mv.KtvMvModel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* loaded from: classes51.dex */
public class ALambdaS39S1300000_5 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS39S1300000_5 aLambdaS39S1300000_5, Object obj) {
        Object obj2;
        String strLIZ;
        C2555409t7 c2555409t7;
        String strLIZIZ;
        C2555409t7 c2555409t72;
        C12M5 c12m5 = (C12M5) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get icon background data success, data: ");
        if (c12m5 != null) {
            obj2 = c12m5.LIZJ;
        } else {
            obj2 = null;
        }
        sb.append(obj2);
        C268930AZc.LIZJ("TextPosterHelper", StringBuilderCache.release(sb));
        Context context = (Context) aLambdaS39S1300000_5.l1;
        String str = "";
        if (c12m5 == null || (c2555409t72 = (C2555409t7) c12m5.LIZJ) == null || (strLIZ = c2555409t72.LIZ()) == null) {
            strLIZ = "";
        }
        String str2 = aLambdaS39S1300000_5.s0;
        if (c12m5 != null && (c2555409t7 = (C2555409t7) c12m5.LIZJ) != null && (strLIZIZ = c2555409t7.LIZIZ()) != null) {
            str = strLIZIZ;
        }
        TextPosterHelper.LIZIZ(context, strLIZ, str2, str, (Function1) aLambdaS39S1300000_5.l3, (Function1) aLambdaS39S1300000_5.l2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS39S1300000_5 aLambdaS39S1300000_5, Object obj) {
        String str;
        String str2;
        Object next;
        C12M5 c12m5 = (C12M5) obj;
        GetAtmosphereVideoResponse getAtmosphereVideoResponse = (GetAtmosphereVideoResponse) c12m5.LIZJ;
        C264810AJg videoInfo = getAtmosphereVideoResponse.getVideoInfo();
        C264810AJg videoInfo2 = getAtmosphereVideoResponse.getVideoInfo();
        if (videoInfo2 != null) {
            str = videoInfo2.b;
            if (str != null && videoInfo != null) {
                C268820AYr c268820AYr = (C268820AYr) aLambdaS39S1300000_5.l2;
                C268840AYt c268840AYt = new C268840AYt(c268820AYr, str, videoInfo.c, videoInfo.e, c268820AYr.LJ, videoInfo.d, aLambdaS39S1300000_5.s0);
                C268820AYr c268820AYr2 = (C268820AYr) aLambdaS39S1300000_5.l2;
                KtvMvModel ktvMvModel = (KtvMvModel) aLambdaS39S1300000_5.l3;
                Function3 function3 = (Function3) aLambdaS39S1300000_5.l1;
                Long l = c268820AYr2.LIZLLL;
                if (l != null) {
                    long jLongValue = l.longValue();
                    if (jLongValue > 0) {
                        c268840AYt.LJIIIZ = Long.valueOf(jLongValue);
                    }
                }
                List<String> list = videoInfo.f;
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (!TextUtils.isEmpty((String) next)) {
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
                c268840AYt.LJIIL = str2;
                ktvMvModel.LJII(c268840AYt, false);
                if (function3 != null) {
                    function3.invoke(c268840AYt, 0, null);
                }
            }
            return Unit.INSTANCE;
        }
        str = null;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("vId/videoInfo is null, ");
        sb.append(c12m5.logId);
        C652010Pb2.LJ(StringBuilderCache.release(sb));
        Function3<? super String, ? super Long, ? super String, Unit> function32 = ((KtvMvModel) aLambdaS39S1300000_5.l3).h;
        if (function32 != null) {
            function32.invoke(str, Long.valueOf(((C268820AYr) aLambdaS39S1300000_5.l2).LIZ), ((C268820AYr) aLambdaS39S1300000_5.l2).LIZJ);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS39S1300000_5(KtvMvModel ktvMvModel, KtvMvModel ktvMvModel2, C268820AYr c268820AYr, String str, Function3<? super C268840AYt, ? super Integer, ? super String, Unit> function3) {
        super(1);
        this.$t = function3;
        this.l3 = ktvMvModel;
        this.l2 = ktvMvModel2;
        this.s0 = c268820AYr;
        this.l1 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS39S1300000_5(Context context, Context context2, String str, Function1<? super String, Unit> function1, Function1<? super Throwable, Unit> function12) {
        super(1);
        this.$t = function12;
        this.l1 = context;
        this.s0 = context2;
        this.l3 = str;
        this.l2 = function1;
    }
}
