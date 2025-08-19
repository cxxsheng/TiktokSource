package kotlin.jvm.internal;

import X.C1027220cjF;
import X.C1046110dDi;
import X.C1049860dJl;
import X.C1049960dJv;
import X.C1074740dxt;
import X.C1093580eSH;
import X.C1317804yz;
import X.C1317904z0;
import X.C2020007ox;
import X.C763260Tq5;
import X.InterfaceC1050370dKa;
import X.InterfaceC1050380dKb;
import X.InterfaceC1065860djZ;
import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.PopoverHelper;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.Constants;
import com.ss.android.ugc.aweme.comment.commentinputmanager.DanmakuMarkHelper;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.model.BaseCommentResponse;
import com.ss.android.ugc.aweme.comment.model.CommentDiggResponse;
import com.ss.android.ugc.aweme.comment.model.CommentItemList;
import com.ss.android.ugc.aweme.comment.model.CommentReplyButtonStruct;
import com.ss.android.ugc.aweme.comment.model.UserLabelColor;
import com.ss.android.ugc.aweme.comment.param.CommentPublishParameters;
import com.ss.android.ugc.aweme.commerce.sdk.feed.image.ImageJumpProductHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LongPressPanelClickEvent;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public class AFLambdaS437S0000000_24 extends Lambda implements Function2 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(17);
    public final int $t;

    public static AFLambdaS437S0000000_24 get$arr$(int i) {
        AFLambdaS437S0000000_24 aFLambdaS437S0000000_24 = (AFLambdaS437S0000000_24) arr$.get(i);
        if (aFLambdaS437S0000000_24 != null) {
            return aFLambdaS437S0000000_24;
        }
        arr$.compareAndSet(i, null, new AFLambdaS437S0000000_24(i));
        return (AFLambdaS437S0000000_24) arr$.get(i);
    }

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
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS437S0000000_24(int i) {
        super(2);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS437S0000000_24 aFLambdaS437S0000000_24, Object obj, Object obj2) {
        LongPressPanelClickEvent event = (LongPressPanelClickEvent) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS437S0000000_24 aFLambdaS437S0000000_24, Object obj, Object obj2) {
        DuxPopover popover = (DuxPopover) obj;
        TextView anchorView = (TextView) obj2;
        Intrinsics.checkNotNullParameter(popover, "popover");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        PopoverHelper.LIZ.showPopoverSmartly(popover, anchorView, 48, true, 0.0f, 0, 0, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS437S0000000_24 aFLambdaS437S0000000_24, Object obj, Object obj2) {
        Context _context = (Context) obj;
        C763260Tq5 dialogConfig = (C763260Tq5) obj2;
        Intrinsics.checkNotNullParameter(_context, "_context");
        Intrinsics.checkNotNullParameter(dialogConfig, "dialogConfig");
        return C1093580eSH.LIZIZ.LIZJ().LJI(_context, dialogConfig);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS437S0000000_24 aFLambdaS437S0000000_24, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        ShareChannelModel channel = (ShareChannelModel) obj2;
        Intrinsics.checkNotNullParameter(channel, "channel");
        channel.f12342m = iIntValue;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS437S0000000_24 aFLambdaS437S0000000_24, Object obj, Object obj2) {
        Context context = (Context) obj;
        C763260Tq5 config = (C763260Tq5) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        return C1093580eSH.LIZIZ.LIZ().LIZ(context, config);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS437S0000000_24 aFLambdaS437S0000000_24, Object obj, Object obj2) {
        Context context = (Context) obj;
        C763260Tq5 config = (C763260Tq5) obj2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        return C1093580eSH.LIZIZ.LIZ().LIZ(context, config);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS437S0000000_24 aFLambdaS437S0000000_24, Object obj, Object obj2) {
        return Integer.valueOf(((InterfaceC1065860djZ) obj2).getPriority() - ((InterfaceC1065860djZ) obj).getPriority());
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS437S0000000_24 aFLambdaS437S0000000_24, Object obj, Object obj2) {
        InterfaceC1050380dKb view = (InterfaceC1050380dKb) obj;
        C1049960dJv model = (C1049960dJv) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(model, "model");
        view.Ra(model.b, model.c);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS437S0000000_24 aFLambdaS437S0000000_24, Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        float fFloatValue = ((Number) obj2).floatValue();
        Lazy lazy = DanmakuMarkHelper.LIZ;
        ((C1049860dJl) lazy.getValue()).LIZ = jLongValue;
        ((C1049860dJl) lazy.getValue()).LIZIZ = fFloatValue;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS437S0000000_24 aFLambdaS437S0000000_24, Object obj, Object obj2) {
        C1074740dxt widgets = (C1074740dxt) obj2;
        Intrinsics.checkNotNullParameter((QModel) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(widgets, "widgets");
        DuxTextView duxTextView = widgets.LIZLLL;
        if (duxTextView != null) {
            duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), R.color.TextReverse));
            duxTextView.setTypeface(Typeface.create("sans-serif-medium", 0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS437S0000000_24 aFLambdaS437S0000000_24, Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        float fFloatValue = ((Number) obj2).floatValue();
        Lazy lazy = DanmakuMarkHelper.LIZ;
        ((C1049860dJl) lazy.getValue()).LIZJ = jLongValue;
        ((C1049860dJl) lazy.getValue()).LIZLLL = fFloatValue;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS437S0000000_24 aFLambdaS437S0000000_24, Object obj, Object obj2) {
        InterfaceC1050370dKa view = (InterfaceC1050370dKa) obj;
        C1049960dJv model = (C1049960dJv) obj2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(model, "model");
        BaseCommentResponse data = model.getData();
        Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.model.CommentDiggResponse");
        CommentDiggResponse commentDiggResponse = (CommentDiggResponse) data;
        commentDiggResponse.setCid(model.b);
        view.yz(commentDiggResponse);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS437S0000000_24 aFLambdaS437S0000000_24, Object obj, Object obj2) {
        long j;
        CommentReplyButtonStruct struct = (CommentReplyButtonStruct) obj;
        C1046110dDi model = (C1046110dDi) obj2;
        Intrinsics.checkNotNullParameter(struct, "struct");
        Intrinsics.checkNotNullParameter(model, "model");
        CommentItemList data = model.getData();
        if (data != null) {
            j = data.cursor;
        } else {
            j = 0;
        }
        struct.LJIJ(j);
        struct.LJIJJ(model.isHasMore());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS437S0000000_24 aFLambdaS437S0000000_24, Object obj, Object obj2) {
        View adLayoutMask = (View) obj;
        MentionEditText editText = (MentionEditText) obj2;
        Intrinsics.checkNotNullParameter(adLayoutMask, "adLayoutMask");
        Intrinsics.checkNotNullParameter(editText, "editText");
        if (adLayoutMask.getVisibility() == 0) {
            adLayoutMask.setVisibility(8);
            editText.setEnabled(true);
            editText.setFocusable(false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS437S0000000_24 aFLambdaS437S0000000_24, Object obj, Object obj2) {
        Aweme aweme;
        String str = (String) obj2;
        if (Intrinsics.areEqual((String) obj, "ImageJumpProductHelper") && (aweme = ImageJumpProductHelper.LIZ) != null) {
            EventBusWrapper.post(new C2020007ox(aweme, str));
            C1027220cjF.LIZIZ().removeFractionListener(ImageJumpProductHelper.LIZJ, null, null, null, null, null, ImageJumpProductHelper.LIZIZ);
            ImageJumpProductHelper.LIZ = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS437S0000000_24 aFLambdaS437S0000000_24, Object obj, Object obj2) {
        String userLabelColor = (String) obj;
        TextView tvLabel = (TextView) obj2;
        Intrinsics.checkNotNullParameter(userLabelColor, "userLabelColor");
        Intrinsics.checkNotNullParameter(tvLabel, "tvLabel");
        if (Intrinsics.areEqual(userLabelColor, UserLabelColor.RED.getColor())) {
            C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(tvLabel);
            c1317904z0LIZ.LIZJ.setCornerRadius(Constants.LIZLLL);
            c1317904z0LIZ.LIZ(R.color.__res_0x7f060156);
            c1317904z0LIZ.LIZJ();
            tvLabel.setTextColor(-1);
        } else {
            C1317904z0 c1317904z0LIZ2 = C1317804yz.LIZ(tvLabel);
            c1317904z0LIZ2.LIZJ.setCornerRadius(Constants.LIZLLL);
            c1317904z0LIZ2.LIZ(R.color.BGInputReverse);
            c1317904z0LIZ2.LIZJ();
            tvLabel.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(tvLabel.getContext(), R.color.TextReverse3));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS437S0000000_24 aFLambdaS437S0000000_24, Object obj, Object obj2) throws JSONException {
        String json;
        long id;
        String uri;
        int stickerType;
        int width;
        Emoji emoji;
        String animateType;
        Emoji emoji2;
        Emoji emoji3;
        Emoji emoji4;
        Emoji emoji5;
        UrlModel animateUrl;
        Emoji emoji6;
        String publishType = (String) obj;
        CommentPublishParameters publishParams = (CommentPublishParameters) obj2;
        Intrinsics.checkNotNullParameter(publishType, "publishType");
        Intrinsics.checkNotNullParameter(publishParams, "publishParams");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("awemeId", publishParams.LIZ());
        jSONObject.put("replyId", publishParams.b);
        jSONObject.put("type", publishType);
        String str = publishParams.a;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        jSONObject.put("text", str);
        Gson gson = GsonProvider.CC.get().getGson();
        List<? extends TextExtraStruct> list = publishParams.c;
        if (list != null) {
            json = GsonProtectorUtils.toJson(gson, list);
        } else {
            json = "[]";
        }
        jSONObject.put("text_extra", json);
        InputContent inputContent = publishParams.y;
        if (inputContent != null && (emoji6 = inputContent.LJ) != null) {
            id = emoji6.getId();
        } else {
            id = 0;
        }
        jSONObject.put("sticker_id", id);
        InputContent inputContent2 = publishParams.y;
        if (inputContent2 == null || (emoji5 = inputContent2.LJ) == null || (animateUrl = emoji5.getAnimateUrl()) == null || (uri = animateUrl.getUri()) == null) {
            uri = "";
        }
        jSONObject.put("sticker_uri", uri);
        InputContent inputContent3 = publishParams.y;
        int height = 0;
        if (inputContent3 != null && (emoji4 = inputContent3.LJ) != null) {
            stickerType = emoji4.getStickerType();
        } else {
            stickerType = 0;
        }
        jSONObject.put("sticker_source", stickerType);
        InputContent inputContent4 = publishParams.y;
        if (inputContent4 != null && (emoji3 = inputContent4.LJ) != null) {
            width = emoji3.getWidth();
        } else {
            width = 0;
        }
        jSONObject.put("sticker_width", width);
        InputContent inputContent5 = publishParams.y;
        if (inputContent5 != null && (emoji2 = inputContent5.LJ) != null) {
            height = emoji2.getHeight();
        }
        jSONObject.put("sticker_height", height);
        InputContent inputContent6 = publishParams.y;
        if (inputContent6 != null && (emoji = inputContent6.LJ) != null && (animateType = emoji.getAnimateType()) != null) {
            str2 = animateType;
        }
        jSONObject.put("sticker_format", str2);
        jSONObject.put("enter_from", publishParams.l);
        jSONObject.put("publish_scene", publishParams.v);
        jSONObject.put("city", publishParams.f);
        ALog.i("luckycatSocialSquareShowKeyBoard", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        EventCenter.enqueueEvent(new Event("socialSquareCommentInputEvent", System.currentTimeMillis(), new DefaultXReadableMapImpl(jSONObject)));
        return Unit.INSTANCE;
    }
}
