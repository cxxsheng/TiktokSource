package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS0S10100000_9 extends Lambda implements Function1 {
    public final int $t;
    public Object l10;
    public String s0;
    public String s1;
    public String s2;
    public String s3;
    public String s4;
    public String s5;
    public String s6;
    public String s7;
    public String s8;
    public String s9;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S10100000_9 aLambdaS0S10100000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", aLambdaS0S10100000_9.s8);
        creativeMobEvent.appendParam("aigc_create_way", aLambdaS0S10100000_9.s0);
        creativeMobEvent.appendParam("click_type", aLambdaS0S10100000_9.s2);
        creativeMobEvent.appendParam("key_words", aLambdaS0S10100000_9.s4);
        creativeMobEvent.appendParam("original_prop_id", aLambdaS0S10100000_9.s5);
        creativeMobEvent.appendParam("enter_method", aLambdaS0S10100000_9.s3);
        creativeMobEvent.appendParam("impr_position", (Integer) aLambdaS0S10100000_9.l10);
        creativeMobEvent.appendParamIfNotNull("prop_id", aLambdaS0S10100000_9.s7);
        creativeMobEvent.appendParamIfNotNull("aigc_type", aLambdaS0S10100000_9.s1);
        creativeMobEvent.appendParamIfNotNull("tab_name", aLambdaS0S10100000_9.s9);
        creativeMobEvent.appendParamIfNotNull("page_type", aLambdaS0S10100000_9.s6);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S10100000_9 aLambdaS0S10100000_9, Object obj) {
        String contentType;
        String strMvTypeStr;
        String lokiId;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("shoot_way", aLambdaS0S10100000_9.s7);
        creativeMobEvent.appendParam("mv_source", aLambdaS0S10100000_9.s6);
        creativeMobEvent.appendParam("enter_from", aLambdaS0S10100000_9.s1);
        NewMvItem newMvItem = (NewMvItem) aLambdaS0S10100000_9.l10;
        Long lValueOf = null;
        if (newMvItem != null) {
            contentType = newMvItem.getContentType();
        } else {
            contentType = null;
        }
        creativeMobEvent.appendParam("content_type", contentType);
        NewMvItem newMvItem2 = (NewMvItem) aLambdaS0S10100000_9.l10;
        if (newMvItem2 != null) {
            strMvTypeStr = newMvItem2.mvTypeStr();
        } else {
            strMvTypeStr = null;
        }
        creativeMobEvent.appendParam("mv_type", strMvTypeStr);
        creativeMobEvent.appendParam("enter_method", aLambdaS0S10100000_9.s2);
        creativeMobEvent.appendParam("group_id", aLambdaS0S10100000_9.s4);
        creativeMobEvent.appendParam("from_group_id", aLambdaS0S10100000_9.s3);
        creativeMobEvent.appendParam("creation_id", aLambdaS0S10100000_9.s0);
        creativeMobEvent.appendParam(AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getShootMobService().getShootCommonParams());
        NewMvItem newMvItem3 = (NewMvItem) aLambdaS0S10100000_9.l10;
        if (newMvItem3 != null && newMvItem3.isJianying()) {
            creativeMobEvent.appendParam("jianying_mv_id", ((NewMvItem) aLambdaS0S10100000_9.l10).getId());
        } else {
            NewMvItem newMvItem4 = (NewMvItem) aLambdaS0S10100000_9.l10;
            if (newMvItem4 != null) {
                lValueOf = Long.valueOf(newMvItem4.getId());
            }
            creativeMobEvent.appendParam("mv_id", lValueOf);
        }
        NewMvItem newMvItem5 = (NewMvItem) aLambdaS0S10100000_9.l10;
        if (newMvItem5 == null || (lokiId = newMvItem5.getLokiId()) == null) {
            lokiId = "";
        }
        creativeMobEvent.appendParam("mv_loki_id", lokiId);
        String str = aLambdaS0S10100000_9.s8;
        if (str != null) {
            creativeMobEvent.appendParam("publish_task_key", str);
        }
        creativeMobEvent.appendParam("music_id", aLambdaS0S10100000_9.s5);
        creativeMobEvent.appendParam("ugid", aLambdaS0S10100000_9.s9);
        creativeMobEvent.appendParam("last_group_id", aLambdaS0S10100000_9.s9);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S10100000_9(String str, String str2, String str3, String str4, String str5, String str6, Integer num, String str7, String str8, String str9, String str10, int i) {
        super(1);
        this.$t = i;
        this.s8 = str;
        this.s0 = str2;
        this.s2 = str3;
        this.s4 = str4;
        this.s5 = str5;
        this.s3 = str6;
        this.l10 = num;
        this.s7 = str7;
        this.s1 = str8;
        this.s9 = str9;
        this.s6 = str10;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S10100000_9(String str, String str2, String str3, NewMvItem newMvItem, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i) {
        super(1);
        this.$t = i;
        this.s7 = str;
        this.s6 = str2;
        this.s1 = str3;
        this.l10 = newMvItem;
        this.s2 = str4;
        this.s4 = str5;
        this.s3 = str6;
        this.s0 = str7;
        this.s8 = str8;
        this.s5 = str9;
        this.s9 = str10;
    }
}
