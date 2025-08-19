package kotlin.jvm.internal;

import X.C2342908zw;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.view.ProductCardView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.longervideo.landscape.common.PlaybackMode;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public class ALambdaS38S1300000_4 extends Lambda implements Function1 {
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
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS38S1300000_4 aLambdaS38S1300000_4, Object obj) {
        final Bitmap bitmap = (Bitmap) obj;
        final ProductCardView productCardView = (ProductCardView) aLambdaS38S1300000_4.l3;
        TextView textView = productCardView.g;
        final ECUrlModel eCUrlModel = (ECUrlModel) aLambdaS38S1300000_4.l1;
        final SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) aLambdaS38S1300000_4.l2;
        final String str = aLambdaS38S1300000_4.s0;
        TimonTransmit.android_view_View_post(textView, new Runnable() { // from class: X.08ig
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (bitmap != null && eCUrlModel != null) {
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, (int) UIUtils.dip2Px(productCardView.getContext(), eCUrlModel.getWidth()), (int) UIUtils.dip2Px(productCardView.getContext(), eCUrlModel.getHeight()), true);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
                    SpannableString spannableString = new SpannableString(ProfileManager.VERSION);
                    Context context = productCardView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    C2188208az c2188208az = new C2188208az(context, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap);
                    c2188208az.a = C047S.LIZ(4);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, c2188208az, 0, 1, 17);
                    spannableStringBuilder.append((CharSequence) spannableString);
                }
                spannableStringBuilder.append((CharSequence) str);
                productCardView.g.setText(spannableStringBuilder);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS38S1300000_4 aLambdaS38S1300000_4, Object obj) throws JSONException {
        String authorUid;
        String id;
        String mob;
        Aweme aweme;
        C2342908zw mob2 = (C2342908zw) obj;
        Intrinsics.checkNotNullParameter(mob2, "$this$mob");
        mob2.LIZIZ("enter_from", aLambdaS38S1300000_4.s0);
        LandscapeFeedItem landscapeFeedItem = (LandscapeFeedItem) aLambdaS38S1300000_4.l2;
        String mob3 = null;
        if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        mob2.LIZIZ("author_id", authorUid);
        LandscapeFeedItem landscapeFeedItem2 = (LandscapeFeedItem) aLambdaS38S1300000_4.l2;
        if (landscapeFeedItem2 != null) {
            id = landscapeFeedItem2.getId();
        } else {
            id = null;
        }
        mob2.LIZIZ("group_id", id);
        PlaybackMode playbackMode = (PlaybackMode) aLambdaS38S1300000_4.l1;
        if (playbackMode != null) {
            mob = playbackMode.getMob();
        } else {
            mob = null;
        }
        mob2.LIZIZ("from_mode", mob);
        PlaybackMode playbackMode2 = (PlaybackMode) aLambdaS38S1300000_4.l3;
        if (playbackMode2 != null) {
            mob3 = playbackMode2.getMob();
        }
        mob2.LIZIZ("to_mode", mob3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS38S1300000_4 aLambdaS38S1300000_4, Object obj) throws JSONException {
        String authorUid;
        String id;
        String mob;
        Aweme aweme;
        C2342908zw mob2 = (C2342908zw) obj;
        Intrinsics.checkNotNullParameter(mob2, "$this$mob");
        mob2.LIZIZ("enter_from", aLambdaS38S1300000_4.s0);
        LandscapeFeedItem landscapeFeedItem = (LandscapeFeedItem) aLambdaS38S1300000_4.l2;
        String mob3 = null;
        if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        mob2.LIZIZ("author_id", authorUid);
        LandscapeFeedItem landscapeFeedItem2 = (LandscapeFeedItem) aLambdaS38S1300000_4.l2;
        if (landscapeFeedItem2 != null) {
            id = landscapeFeedItem2.getId();
        } else {
            id = null;
        }
        mob2.LIZIZ("group_id", id);
        PlaybackMode playbackMode = (PlaybackMode) aLambdaS38S1300000_4.l1;
        if (playbackMode != null) {
            mob = playbackMode.getMob();
        } else {
            mob = null;
        }
        mob2.LIZIZ("from_mode", mob);
        PlaybackMode playbackMode2 = (PlaybackMode) aLambdaS38S1300000_4.l3;
        if (playbackMode2 != null) {
            mob3 = playbackMode2.getMob();
        }
        mob2.LIZIZ("to_mode", mob3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S1300000_4(ProductCardView productCardView, ECUrlModel eCUrlModel, SpannableStringBuilder spannableStringBuilder, String str, int i) {
        super(1);
        this.$t = i;
        this.l3 = productCardView;
        this.l1 = eCUrlModel;
        this.l2 = spannableStringBuilder;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS38S1300000_4(String str, LandscapeFeedItem landscapeFeedItem, PlaybackMode playbackMode, PlaybackMode playbackMode2, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l2 = landscapeFeedItem;
        this.l1 = playbackMode;
        this.l3 = playbackMode2;
    }
}
