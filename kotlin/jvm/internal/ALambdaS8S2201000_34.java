package kotlin.jvm.internal;

import X.C1723450uqC;
import X.C1729010uzA;
import X.C1729040uzD;
import X.C1754850veq;
import X.C1838840xqJ;
import X.C20433414qf;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.abtest.IMRecoverMsgDeleteExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.report.ChatLinearLayoutTrackManager;
import com.ss.android.ugc.aweme.im.sdk.abtest.ConvCellSmartPredictExp;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes29.dex */
public class ALambdaS8S2201000_34 extends Lambda implements Function0 {
    public final int $t;
    public int i4;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS8S2201000_34 aLambdaS8S2201000_34) {
        String str = aLambdaS8S2201000_34.s1;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = aLambdaS8S2201000_34.s0;
        if (str3 != null) {
            str2 = str3;
        }
        C1729010uzA.LIZIZ(new C1729040uzD("add_item", str, str2), new ALambdaS123S0201000_34((ChatLinearLayoutTrackManager) aLambdaS8S2201000_34.l3, (View) aLambdaS8S2201000_34.l2, aLambdaS8S2201000_34.i4, 1));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS8S2201000_34 aLambdaS8S2201000_34) {
        String str = aLambdaS8S2201000_34.s1;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = aLambdaS8S2201000_34.s0;
        if (str3 != null) {
            str2 = str3;
        }
        C1729010uzA.LIZIZ(new C1729040uzD("remove_item", str, str2), new ALambdaS123S0201000_34((ChatLinearLayoutTrackManager) aLambdaS8S2201000_34.l3, aLambdaS8S2201000_34.i4, (RecyclerView.Recycler) aLambdaS8S2201000_34.l2, 2));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS8S2201000_34 aLambdaS8S2201000_34) {
        C1754850veq.LIZ(aLambdaS8S2201000_34.i4, aLambdaS8S2201000_34.s0, aLambdaS8S2201000_34.s1, false);
        C1838840xqJ c1838840xqJ = C1838840xqJ.LIZIZ;
        if (c1838840xqJ.LIZJ().LJIIL(aLambdaS8S2201000_34.s0)) {
            c1838840xqJ.quit().LJFF((Context) aLambdaS8S2201000_34.l2, false, aLambdaS8S2201000_34.s0, null);
        } else {
            C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
            final String str = aLambdaS8S2201000_34.s0;
            final Conversation conversation = (Conversation) aLambdaS8S2201000_34.l3;
            c20433414qfLIZ.LIZLLL(str, new IRequestListener<String>() { // from class: X.0uut
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    Integer numValueOf;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("GroupSession delete conversation failed: ");
                    sb.append(str);
                    sb.append(", ");
                    String statusMsg = null;
                    if (iMError != null) {
                        numValueOf = Integer.valueOf(iMError.getCode());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append(", ");
                    if (iMError != null) {
                        statusMsg = iMError.getStatusMsg();
                    }
                    sb.append(statusMsg);
                    CrashlyticsWrapper.log(StringBuilderCache.release(sb));
                    C1745020vOz.LJII(C1740710vI2.LIZJ(), R.string.__res_0x7f113eeb, 0, 12);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(String str2) {
                    String conversationId;
                    if (ConvCellSmartPredictExp.LIZ()) {
                        C1754270vdu.LIZIZ().LJJIIJ(str);
                    }
                    if (IMRecoverMsgDeleteExp.LIZ() && GroupConfigsManager.LJIILIIL(conversation)) {
                        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                        Conversation conversation2 = conversation;
                        if (conversation2 != null) {
                            conversationId = conversation2.getConversationId();
                        } else {
                            conversationId = null;
                        }
                        Keva keva = c1754050vdYLJ.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("key_airborne_hint_show_prefix_");
                        sb.append(conversationId);
                        keva.storeLong(StringBuilderCache.release(sb), 0L);
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S2201000_34(String str, String str2, ChatLinearLayoutTrackManager chatLinearLayoutTrackManager, int i, RecyclerView.Recycler recycler, int i2) {
        super(0);
        this.$t = i2;
        this.s1 = str;
        this.s0 = str2;
        this.l3 = chatLinearLayoutTrackManager;
        this.i4 = i;
        this.l2 = recycler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S2201000_34(String str, String str2, int i, Context context, Conversation conversation, int i2) {
        super(0);
        this.$t = i2;
        this.s0 = str;
        this.s1 = str2;
        this.i4 = i;
        this.l2 = context;
        this.l3 = conversation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS8S2201000_34(String str, String str2, ChatLinearLayoutTrackManager chatLinearLayoutTrackManager, View view, int i, int i2) {
        super(0);
        this.$t = i2;
        this.s1 = str;
        this.s0 = str2;
        this.l3 = chatLinearLayoutTrackManager;
        this.l2 = view;
        this.i4 = i;
    }
}
