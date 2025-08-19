package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharelongvideo;

import X.C05I4;
import X.C0MFG;
import X.C0MFH;
import X.C0MU7;
import X.C0MXR;
import X.C0MZ8;
import X.C1732510v4o;
import X.C1740710vI2;
import X.C1866710yZG;
import X.C555440Ljf;
import X.C580150MiQ;
import X.InterfaceC581950MlK;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLongVideoContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.ImResUtilKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes6.dex */
public final class ShareLongVideoCellUI extends AbsCellUI<ShareLongVideoState> {
    public static final C580150MiQ Companion = new Object() { // from class: X.0MiQ
    };
    public ShareLongVideoContent content;
    public Message currentMessage;
    public C1732510v4o invalidHolder;
    public boolean isSelfMessage;
    public C0MU7 itemData;
    public final Lazy ivCover$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 367));
    public final Lazy tvEpisodeType$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 369));
    public final Lazy tvTitle$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 371));
    public final Lazy tvTitleExtra$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 372));
    public final Lazy tvScore$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 370));
    public final Lazy tvDescriptions$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 368));
    public final C0MZ8 alphaAnimTouchHandle = new C0MZ8();
    public final View.OnLongClickListener longClickListener = new View.OnLongClickListener() { // from class: X.0BDb
        @Override // android.view.View.OnLongClickListener
        public final boolean onLongClick(View view) {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                return LIZ(this, view);
            }
            OperateMonitor.onLongClick(view, ViewOnLongClickListenerC288680BDb.class.getName());
            return LIZ(this, view);
        }

        public static boolean LIZ(ViewOnLongClickListenerC288680BDb viewOnLongClickListenerC288680BDb, View view) {
            String simpleName;
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",3,");
                    sb.append(viewOnLongClickListenerC288680BDb.toString());
                    sb.append(',');
                    if (view == null) {
                        simpleName = null;
                    } else {
                        simpleName = view.getClass().getSimpleName();
                    }
                    sb.append(simpleName);
                    sb.append(',');
                    sb.append(strLIZ);
                    C0XNL.LIZJ.LIZ(sb.toString());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.sharelongvideo.ShareLongVideoCellUI$longClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_onlymigration_sharelongvideo_ShareLongVideoCellUI$longClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
            }
            CellInteract cellInteractLIZ = viewOnLongClickListenerC288680BDb.a.getMHolderContext().LIZ();
            if (cellInteractLIZ != null) {
                Intrinsics.checkNotNull(view);
                cellInteractLIZ.LJJJJJ(view);
            }
            if (Boolean.TRUE != null) {
                return true;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
        }
    };

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.c_b_res_0x7f0a1945;
    }

    public final ShareLongVideoContent getContent() {
        return this.content;
    }

    public final C0MU7 getItemData() {
        return this.itemData;
    }

    public final boolean isSelfMessage() {
        return this.isSelfMessage;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
    }

    private final RemoteImageView getIvCover() {
        Object value = this.ivCover$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RemoteImageView) value;
    }

    private final IMUser getMMine() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.y;
        }
        return null;
    }

    private final DuxTextView getTvDescriptions() {
        Object value = this.tvDescriptions$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextView) value;
    }

    private final DuxTextView getTvEpisodeType() {
        Object value = this.tvEpisodeType$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextView) value;
    }

    private final DuxTextView getTvScore() {
        Object value = this.tvScore$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextView) value;
    }

    private final DuxTextView getTvTitle() {
        Object value = this.tvTitle$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextView) value;
    }

    private final DuxTextView getTvTitleExtra() {
        Object value = this.tvTitleExtra$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DuxTextView) value;
    }

    public final Message getCurrentMessage() {
        Message message = this.currentMessage;
        if (message != null) {
            return message;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentMessage");
        return null;
    }

    private final SessionInfo getMSessionInfo() {
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            return cellInteractLIZ.LJJJJIZL(ShareLongVideoCellLogic.class);
        }
        return null;
    }

    public final C0MU7 getItem() {
        C0MXR<?> c0mxr;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null) {
            c0mxr = cellInteractLIZ.b;
        } else {
            c0mxr = null;
        }
        Intrinsics.checkNotNull(c0mxr, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.share.ShareLongVideoData");
        return (C0MU7) c0mxr;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        String logPb;
        String awemeId;
        String groupSource;
        String string;
        String albumId;
        String episodeId;
        Integer payType;
        super.onAttachedToWindow();
        ShareLongVideoContent shareLongVideoContent = this.content;
        String string2 = null;
        if (!(shareLongVideoContent instanceof ShareLongVideoContent)) {
            shareLongVideoContent = null;
        }
        Pair[] pairArr = new Pair[10];
        pairArr[0] = TuplesKt.to("enter_from", "chat");
        pairArr[1] = TuplesKt.to("previous_page", "chat");
        pairArr[2] = TuplesKt.to("show_type", "base");
        if (shareLongVideoContent != null) {
            logPb = shareLongVideoContent.getLogPb();
        } else {
            logPb = null;
        }
        pairArr[3] = TuplesKt.to("log_pb", logPb);
        if (shareLongVideoContent != null) {
            awemeId = shareLongVideoContent.getAwemeId();
        } else {
            awemeId = null;
        }
        pairArr[4] = TuplesKt.to("group_id", awemeId);
        if (shareLongVideoContent != null) {
            groupSource = shareLongVideoContent.getGroupSource();
        } else {
            groupSource = null;
        }
        pairArr[5] = TuplesKt.to("group_source", groupSource);
        if (shareLongVideoContent != null) {
            string = Long.valueOf(shareLongVideoContent.getEpisodeType()).toString();
        } else {
            string = null;
        }
        pairArr[6] = TuplesKt.to("episode_type", string);
        if (shareLongVideoContent != null) {
            albumId = shareLongVideoContent.getAlbumId();
        } else {
            albumId = null;
        }
        pairArr[7] = TuplesKt.to("album_id", albumId);
        if (shareLongVideoContent != null) {
            episodeId = shareLongVideoContent.getEpisodeId();
        } else {
            episodeId = null;
        }
        pairArr[8] = TuplesKt.to("episode_id", episodeId);
        if (shareLongVideoContent != null && (payType = shareLongVideoContent.getPayType()) != null) {
            string2 = payType.toString();
        }
        pairArr[9] = TuplesKt.to("payment_type", string2);
        C1866710yZG.LJFF("video_lv_show", MapsKt__MapsKt.mapOf(pairArr));
    }

    public final void setContent(ShareLongVideoContent shareLongVideoContent) {
        this.content = shareLongVideoContent;
    }

    public final void setItemData(C0MU7 c0mu7) {
        this.itemData = c0mu7;
    }

    public final void setSelfMessage(boolean z) {
        this.isSelfMessage = z;
    }

    public final void setCurrentMessage(Message message) {
        Intrinsics.checkNotNullParameter(message, "<set-?>");
        this.currentMessage = message;
    }

    private final void bindTitle(String str) {
        DuxTextView tvTitle = getTvTitle();
        if (tvTitle != null) {
            tvTitle.setText(str);
        }
    }

    private final void bindCover(UrlModel urlModel) {
        C555440Ljf c555440Ljf = new C555440Ljf(getIvCover());
        c555440Ljf.LIZ.setUrlModel(urlModel);
        c555440Ljf.LIZ("cause_ShareLongVideoViewHolder");
        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
    }

    private final void bindScore(String str) {
        float fFloatValue;
        Float floatOrNull;
        if (str != null && (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str)) != null) {
            fFloatValue = floatOrNull.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        DuxTextView tvScore = getTvScore();
        if (tvScore != null) {
            if (fFloatValue < 8.0f) {
                str = "";
            }
            tvScore.setText(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onSetClickListener(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onSetClickListener(parent);
        C1732510v4o c1732510v4o = this.invalidHolder;
        if (c1732510v4o != null) {
            C1732510v4o.LIZLLL(c1732510v4o, getItemView(), this.longClickListener);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
        this.invalidHolder = new C1732510v4o();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d19bb, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    private final float getCharWidth(int i, String str) {
        Paint paint = new Paint();
        paint.setColor(ResourcesCompat.getColor(C1740710vI2.LIZJ().getResources(), R.color.ConstTextInverse, null));
        paint.setAntiAlias(true);
        paint.setTextAlign(Paint.Align.LEFT);
        paint.setTextSize(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        return paint.measureText(str);
    }

    private final void bindEpisodeType(String str, int i) {
        if (!TextUtils.equals(str, "正片") && !TextUtils.equals(str, "")) {
            DuxTextView tvEpisodeType = getTvEpisodeType();
            if (tvEpisodeType != null) {
                tvEpisodeType.setVisibility(0);
            }
            if (i != 2 && i != 3) {
                if (i != 7) {
                    DuxTextView tvEpisodeType2 = getTvEpisodeType();
                    if (tvEpisodeType2 != null) {
                        tvEpisodeType2.setBackgroundResource(R.drawable.im_bg_badge_radius_2);
                    }
                    DuxTextView tvEpisodeType3 = getTvEpisodeType();
                    if (tvEpisodeType3 != null) {
                        tvEpisodeType3.setTextColor(ImResUtilKt.getColor(R.color.ConstTextInverse));
                    }
                } else {
                    DuxTextView tvEpisodeType4 = getTvEpisodeType();
                    if (tvEpisodeType4 != null) {
                        tvEpisodeType4.setBackgroundResource(R.drawable.im_bg_share_long_video_vip_tag);
                    }
                    DuxTextView tvEpisodeType5 = getTvEpisodeType();
                    if (tvEpisodeType5 != null) {
                        tvEpisodeType5.setTextColor(ImResUtilKt.getColor(R.color.__res_0x7f0610df));
                    }
                }
            } else {
                DuxTextView tvEpisodeType6 = getTvEpisodeType();
                if (tvEpisodeType6 != null) {
                    tvEpisodeType6.setBackgroundResource(R.drawable.im_bg_share_long_video_label_pay);
                }
                DuxTextView tvEpisodeType7 = getTvEpisodeType();
                if (tvEpisodeType7 != null) {
                    tvEpisodeType7.setTextColor(ImResUtilKt.getColor(R.color.__res_0x7f0610de));
                }
            }
            DuxTextView tvEpisodeType8 = getTvEpisodeType();
            if (tvEpisodeType8 != null) {
                tvEpisodeType8.setText(str);
                return;
            }
            return;
        }
        DuxTextView tvEpisodeType9 = getTvEpisodeType();
        if (tvEpisodeType9 == null) {
            return;
        }
        tvEpisodeType9.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) throws Resources.NotFoundException {
        onBindState((ShareLongVideoState) c05i4, i, (List<? extends Object>) list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onBindState(ShareLongVideoState state, int i, List<? extends Object> payloads) throws Resources.NotFoundException {
        Object obj;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        C0MU7 c0mu7 = null;
        if (cellInteractLIZ != null) {
            obj = cellInteractLIZ.b;
        } else {
            obj = null;
        }
        if (obj instanceof C0MU7) {
            c0mu7 = (C0MU7) obj;
        }
        this.itemData = c0mu7;
        Message msg$im_chatroom_base_release = state.getMsg$im_chatroom_base_release();
        Intrinsics.checkNotNull(msg$im_chatroom_base_release);
        setCurrentMessage(msg$im_chatroom_base_release);
        this.content = state.getContent$im_chatroom_base_release();
        this.isSelfMessage = getCurrentMessage().isSelf();
        ShareLongVideoContent shareLongVideoContent = (ShareLongVideoContent) getItem().LIZIZ;
        if (shareLongVideoContent == null) {
            return;
        }
        bindCover(shareLongVideoContent.getCover());
        bindEpisodeType(shareLongVideoContent.getLabelText(), shareLongVideoContent.getLabel());
        String title = shareLongVideoContent.getTitle();
        String str = "";
        if (title == null) {
            title = "";
        }
        bindTitle(title);
        String score = shareLongVideoContent.getScore();
        if (score != null) {
            str = score;
        }
        bindScore(str);
        int rank = shareLongVideoContent.getRank();
        int seqCount = shareLongVideoContent.getSeqCount();
        List<Integer> typeList = shareLongVideoContent.getTypeList();
        if (typeList == null) {
            typeList = new ArrayList<>(0);
        }
        int label = shareLongVideoContent.getLabel();
        String labelText = shareLongVideoContent.getLabelText();
        List<String> rewardList = shareLongVideoContent.getRewardList();
        if (rewardList == null) {
            rewardList = new ArrayList<>(0);
        }
        List<String> typeStringList = shareLongVideoContent.getTypeStringList();
        if (typeStringList == null) {
            typeStringList = new ArrayList<>(0);
        }
        List<String> topicStringList = shareLongVideoContent.getTopicStringList();
        if (topicStringList == null) {
            topicStringList = new ArrayList<>(0);
        }
        bindSubtitles(rank, seqCount, typeList, label, labelText, rewardList, typeStringList, topicStringList);
        InterfaceC581950MlK mHolderContext = getMHolderContext();
        C0MFG c0mfg = C0MFH.m1;
        ALambdaS950S0100000_13 aLambdaS950S0100000_13 = new ALambdaS950S0100000_13(shareLongVideoContent, 39);
        c0mfg.getClass();
        mHolderContext.LIZLLL(C0MFG.LIZ(aLambdaS950S0100000_13));
        C1732510v4o c1732510v4o = this.invalidHolder;
        if (c1732510v4o != null) {
            c1732510v4o.LIZ(getItemView(), getCurrentMessage(), shareLongVideoContent, payloads);
        }
    }

    private final void setSubtitleSpannable(TextView textView, String str, String str2, final int i, final Drawable drawable, final int i2) {
        StringBuilder sb = new StringBuilder();
        if (!StringsKt__StringsKt.isBlank(str)) {
            sb.append(str);
        }
        if (!StringsKt__StringsKt.isBlank(str2)) {
            if (!StringsKt__StringsKt.isBlank(sb)) {
                sb.append(' ');
            }
            sb.append(str2);
        }
        SpannableString spannableString = new SpannableString(sb);
        if (str.length() > 0 && drawable != null) {
            drawable.setBounds(0, 0, ((int) getCharWidth(i2, str)) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i2 + 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            final float fApplyDimension = TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ImageSpan(fApplyDimension, i2, i, drawable) { // from class: X.08bT
                public final float a;
                public final int b;
                public final int c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(drawable);
                    Intrinsics.checkNotNullParameter(drawable, "drawable");
                    this.a = fApplyDimension;
                    this.b = i2;
                    this.c = i;
                }

                @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                public final void draw(Canvas canvas, CharSequence charSequence, int i3, int i4, float f, int i5, int i6, int i7, Paint paint) {
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    Intrinsics.checkNotNullParameter(paint, "paint");
                    Drawable drawable2 = getDrawable();
                    int i8 = ((i7 - i5) / 2) - (drawable2.getBounds().bottom / 2);
                    canvas.save();
                    canvas.translate(f, i8);
                    drawable2.draw(canvas);
                    if (charSequence != null) {
                        Paint paint2 = new Paint();
                        paint2.setColor(this.c);
                        paint2.setAntiAlias(true);
                        paint2.setTextAlign(Paint.Align.LEFT);
                        paint2.setTextSize(UIUtils.dip2Px(C1740710vI2.LIZJ(), this.b));
                        canvas.drawText(charSequence.subSequence(i3, i4).toString(), this.a, drawable2.getBounds().bottom - paint.getFontMetricsInt().descent, paint2);
                    }
                    canvas.restore();
                }
            }, 0, str.length(), 17);
        }
        textView.setText(spannableString);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void bindSubtitles(int r10, int r11, java.util.List<java.lang.Integer> r12, int r13, java.lang.String r14, java.util.List<java.lang.String> r15, java.util.List<java.lang.String> r16, java.util.List<java.lang.String> r17) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharelongvideo.ShareLongVideoCellUI.bindSubtitles(int, int, java.util.List, int, java.lang.String, java.util.List, java.util.List, java.util.List):void");
    }
}
