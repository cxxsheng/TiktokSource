package kotlin.jvm.internal;

import X.C0WUC;
import X.C19460310y6;
import android.os.Bundle;
import android.widget.TextView;
import com.bytedance.ies.xelement.LynxSeekerManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.following.group.FollowGroupSelectFragment;
import com.ss.android.ugc.aweme.following.group.viewModel.FollowingGroupSelectViewModel;
import com.ss.android.ugc.aweme.hamlet.impl.debugBall.DebugPanelManager;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class ALambdaS1006S0100000_20 extends Lambda implements Function3 {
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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1006S0100000_20(FollowGroupSelectFragment followGroupSelectFragment, int i) {
        super(3);
        this.$t = i;
        this.l0 = followGroupSelectFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1006S0100000_20(LynxSeekerManager lynxSeekerManager, int i) {
        super(3);
        this.$t = i;
        this.l0 = lynxSeekerManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1006S0100000_20(DebugPanelManager debugPanelManager, int i) {
        super(3);
        this.$t = i;
        this.l0 = debugPanelManager;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1006S0100000_20 aLambdaS1006S0100000_20, Object obj, Object obj2, Object obj3) {
        float fFloatValue = ((Number) obj).floatValue();
        ((Number) obj2).floatValue();
        C0WUC.LJII = fFloatValue;
        TextView textView = ((DebugPanelManager) aLambdaS1006S0100000_20.l0).LJIJJLI;
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FPS：\r");
            sb.append(fFloatValue);
            textView.setText(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS1006S0100000_20 aLambdaS1006S0100000_20, Object obj, Object obj2, Object obj3) {
        float fFloatValue = ((Number) obj).floatValue();
        ((Number) obj2).floatValue();
        JSONObject jSONObject = (JSONObject) obj3;
        C0WUC.LJI = fFloatValue;
        TextView textView = ((DebugPanelManager) aLambdaS1006S0100000_20.l0).LJIJJ;
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SC内存：\r");
            sb.append(fFloatValue);
            sb.append("MB");
            textView.setText(StringBuilderCache.release(sb));
        }
        if (jSONObject != null) {
            DebugPanelManager debugPanelManager = (DebugPanelManager) aLambdaS1006S0100000_20.l0;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("unity内存详情(Byte)：");
            sb2.append(jSONObject);
            String strRelease = StringBuilderCache.release(sb2);
            debugPanelManager.getClass();
            DebugPanelManager.LJIILL(strRelease);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS1006S0100000_20 r3, java.lang.Object r4, java.lang.Object r5, java.lang.Object r6) {
        /*
            java.lang.String r4 = (java.lang.String) r4
            java.util.Map r5 = (java.util.Map) r5
            X.0WqI r6 = (X.C839830WqI) r6
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "<anonymous parameter 2>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.util.Map r2 = kotlin.collections.MapsKt.emptyMap()
            int r1 = r4.hashCode()
            r0 = 831845681(0x3194f531, float:4.335242E-9)
            if (r1 == r0) goto L85
            r0 = 1507777852(0x59dedd3c, float:7.8413368E15)
            if (r1 == r0) goto L7c
            r0 = 1971816291(0x75878763, float:3.4360647E32)
            if (r1 != r0) goto L34
            java.lang.String r1 = "seekend"
            boolean r0 = r4.equals(r1)
            if (r0 != 0) goto L37
        L34:
            java.lang.String r1 = ""
            r5 = r2
        L37:
            java.lang.Object r0 = r3.l0
            com.bytedance.ies.xelement.LynxSeekerManager r0 = (com.bytedance.ies.xelement.LynxSeekerManager) r0
            com.lynx.tasm.behavior.LynxContext r0 = r0.getLynxContext()
            if (r0 == 0) goto L91
            com.lynx.tasm.EventEmitter r4 = r0.getEventEmitter()
            if (r4 == 0) goto L91
            int r0 = r1.length()
            if (r0 <= 0) goto L91
            java.lang.Object r0 = r3.l0
            com.bytedance.ies.xelement.LynxSeekerManager r0 = (com.bytedance.ies.xelement.LynxSeekerManager) r0
            com.lynx.tasm.event.LynxDetailEvent r3 = new com.lynx.tasm.event.LynxDetailEvent
            int r0 = r0.getSign()
            r3.<init>(r0, r1)
            java.util.Set r0 = r5.entrySet()
            java.util.Iterator r2 = r0.iterator()
        L62:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L8e
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            r3.addDetail(r1, r0)
            goto L62
        L7c:
            java.lang.String r1 = "seekchanged"
            boolean r0 = r4.equals(r1)
            if (r0 != 0) goto L37
            goto L34
        L85:
            java.lang.String r1 = "seekbegin"
            boolean r0 = r4.equals(r1)
            if (r0 != 0) goto L37
            goto L34
        L8e:
            r4.sendCustomEvent(r3)
        L91:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1006S0100000_20.invoke$0(kotlin.jvm.internal.ALambdaS1006S0100000_20, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1006S0100000_20 aLambdaS1006S0100000_20, Object obj, Object obj2, Object obj3) {
        String string;
        String string2;
        int iIntValue = ((Number) obj).intValue();
        long jLongValue = ((Number) obj2).longValue();
        String filterType = (String) obj3;
        Intrinsics.checkNotNullParameter(filterType, "filterType");
        FollowingGroupSelectViewModel followingGroupSelectViewModelVV = ((FollowGroupSelectFragment) aLambdaS1006S0100000_20.l0).vV();
        followingGroupSelectViewModelVV.getClass();
        followingGroupSelectViewModelVV.o = filterType;
        Map<Integer, String> map = C19460310y6.LIZ;
        FollowGroupSelectFragment followGroupSelectFragment = (FollowGroupSelectFragment) aLambdaS1006S0100000_20.l0;
        String str = followGroupSelectFragment.d;
        Bundle arguments = followGroupSelectFragment.getArguments();
        String string3 = null;
        if (arguments != null) {
            string = arguments.getString("previous_page");
        } else {
            string = null;
        }
        Bundle arguments2 = ((FollowGroupSelectFragment) aLambdaS1006S0100000_20.l0).getArguments();
        if (arguments2 != null) {
            string2 = arguments2.getString("follow_group_name");
        } else {
            string2 = null;
        }
        Bundle arguments3 = ((FollowGroupSelectFragment) aLambdaS1006S0100000_20.l0).getArguments();
        if (arguments3 != null) {
            string3 = arguments3.getString("follow_group_type");
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("previous_page", string);
        eventMapBuilderNewBuilder.appendParam("filter_type", filterType);
        eventMapBuilderNewBuilder.appendParam("follow_group_name", string2);
        eventMapBuilderNewBuilder.appendParam("follow_group_type", string3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_group_edit_filter", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "logFollowGroupEditFilter", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
        ((FollowGroupSelectFragment) aLambdaS1006S0100000_20.l0).vV().Yk1(iIntValue, jLongValue);
        return Unit.INSTANCE;
    }
}
