package kotlin.jvm.internal;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.HotspotAnchorStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes14.dex */
public class ALambdaS41S1400000_20 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS41S1400000_20 aLambdaS41S1400000_20) {
        String str;
        String str2;
        String str3;
        HotspotAnchorStruct hotspotAnchorStruct;
        HotspotAnchorStruct hotspotAnchorStruct2;
        HotspotAnchorStruct hotspotAnchorStruct3;
        ((View.OnClickListener) aLambdaS41S1400000_20.l2).onClick((TextView) aLambdaS41S1400000_20.l4);
        Aweme aweme = (Aweme) aLambdaS41S1400000_20.l1;
        if (aweme == null || (hotspotAnchorStruct3 = aweme.hotspotCommentEntrance) == null || (str = hotspotAnchorStruct3.schema) == null) {
            str = "";
        }
        if (!TextUtils.isEmpty(str)) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute((Context) aLambdaS41S1400000_20.l3, str);
            Aweme aweme2 = (Aweme) aLambdaS41S1400000_20.l1;
            String aid = null;
            if (aweme2 != null && (hotspotAnchorStruct2 = aweme2.hotspotCommentEntrance) != null) {
                str2 = hotspotAnchorStruct2.text;
            } else {
                str2 = null;
            }
            smartRouteBuildRoute.withParam(MiPushMessage.KEY_TITLE, str2);
            Aweme aweme3 = (Aweme) aLambdaS41S1400000_20.l1;
            if (aweme3 != null && (hotspotAnchorStruct = aweme3.hotspotCommentEntrance) != null) {
                str3 = hotspotAnchorStruct.dataSource;
            } else {
                str3 = null;
            }
            smartRouteBuildRoute.withParam("data_source", str3);
            Aweme aweme4 = (Aweme) aLambdaS41S1400000_20.l1;
            if (aweme4 != null) {
                aid = aweme4.getAid();
            }
            smartRouteBuildRoute.withParam("group_id", aid);
            smartRouteBuildRoute.withParam("previous_page", aLambdaS41S1400000_20.s0);
            smartRouteBuildRoute.open();
        } else {
            ALog.e("HotSpotDiscussCommentInnerHeader", "scheme is empty");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS41S1400000_20 aLambdaS41S1400000_20) {
        String str;
        String str2;
        String str3;
        HotspotAnchorStruct hotspotAnchorStruct;
        HotspotAnchorStruct hotspotAnchorStruct2;
        HotspotAnchorStruct hotspotAnchorStruct3;
        ((View.OnClickListener) aLambdaS41S1400000_20.l2).onClick((TextView) aLambdaS41S1400000_20.l4);
        Aweme aweme = (Aweme) aLambdaS41S1400000_20.l1;
        if (aweme == null || (hotspotAnchorStruct3 = aweme.hotspotLatestProgressEntrance) == null || (str = hotspotAnchorStruct3.schema) == null) {
            str = "";
        }
        if (!TextUtils.isEmpty(str)) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute((Context) aLambdaS41S1400000_20.l3, str);
            Aweme aweme2 = (Aweme) aLambdaS41S1400000_20.l1;
            String aid = null;
            if (aweme2 != null && (hotspotAnchorStruct2 = aweme2.hotspotLatestProgressEntrance) != null) {
                str2 = hotspotAnchorStruct2.text;
            } else {
                str2 = null;
            }
            smartRouteBuildRoute.withParam(MiPushMessage.KEY_TITLE, str2);
            Aweme aweme3 = (Aweme) aLambdaS41S1400000_20.l1;
            if (aweme3 != null && (hotspotAnchorStruct = aweme3.hotspotLatestProgressEntrance) != null) {
                str3 = hotspotAnchorStruct.dataSource;
            } else {
                str3 = null;
            }
            smartRouteBuildRoute.withParam("data_source", str3);
            Aweme aweme4 = (Aweme) aLambdaS41S1400000_20.l1;
            if (aweme4 != null) {
                aid = aweme4.getAid();
            }
            smartRouteBuildRoute.withParam("group_id", aid);
            smartRouteBuildRoute.withParam("previous_page", aLambdaS41S1400000_20.s0);
            smartRouteBuildRoute.open();
        } else {
            ALog.e("HotSpotLatestProgressCommentInnerHeader", "scheme is empty");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS41S1400000_20(View.OnClickListener onClickListener, TextView textView, Aweme aweme, Context context, String str, int i) {
        super(0);
        this.$t = i;
        this.l2 = onClickListener;
        this.l4 = textView;
        this.l1 = aweme;
        this.l3 = context;
        this.s0 = str;
    }
}
