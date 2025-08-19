package com.ss.android.ugc.aweme.dsp.luna;

import X.C2196311Aqo;
import X.C2196321Aqp;
import X.C2196331Aqq;
import X.C2196351Aqs;
import X.C2197541Asn;
import X.C2197801AtD;
import X.C2198111Ati;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.text.style.ImageSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.widget.ImageViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.GuideUseLunaDialogInfoResponse;
import com.ss.android.ugc.aweme.apibean.GuideUseLunaDialogUserRelation;
import com.ss.android.ugc.aweme.apibean.SingleSongInfo;
import com.ss.android.ugc.aweme.dsp.common.utils.DialogElement;
import com.ss.android.ugc.aweme.dsp.common.utils.DialogTouchArea;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil;
import com.ss.android.ugc.aweme.dsp.download.ILunaDownloadButton;
import com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaNewStyle11Dialog;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import kotlin.jvm.internal.ALambdaS982S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes42.dex */
public final class GuideUseLunaNewStyle11Dialog extends BaseGuideUseLunaNewStyleDialog<GuideUseLunaDialogInfoResponse> {
    public DuxImageView cancelButtonIcon;
    public final DebounceOnClickListener clickListener;
    public LunaGuideUseDialogCommentListView commentListInfoView;
    public View dialogBg;
    public final ILunaDownloadButton.GuideSceneStyle downLoadBtnType;
    public ViewTreeObserver.OnGlobalLayoutListener globalLayoutListener;
    public View icCoverPlay;
    public SmartImageView ivDialogBlurBg;
    public View lyCover;
    public View trackMask;
    public TextView tvArtistName;
    public TextView tvCollectNum;
    public TextView tvRelationTag;
    public TextView tvSubTitle;

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d23ea;
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog
    public DebounceOnClickListener getClickListener() {
        return this.clickListener;
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog
    public ILunaDownloadButton.GuideSceneStyle getDownLoadBtnType() {
        return this.downLoadBtnType;
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog
    public void onGuideUseDialogInfoLoadFail() {
        LunaGuideUseDialogCommentListView lunaGuideUseDialogCommentListView = this.commentListInfoView;
        if (lunaGuideUseDialogCommentListView != null) {
            lunaGuideUseDialogCommentListView.LIZ(null);
        }
        TextView textView = this.tvRelationTag;
        if (textView != null) {
            textView.setVisibility(8);
        }
        TextView textView2 = this.tvCollectNum;
        if (textView2 != null) {
            textView2.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog
    public void initView() {
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        C2197801AtD commentListAdapter;
        super.initView();
        SmartImageView ivTrackCover = getIvTrackCover();
        if (ivTrackCover != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(ivTrackCover, getClickListener());
        }
        this.tvArtistName = (TextView) findViewById(R.id._1pd_res_0x7f0ab42e);
        TextView textView = (TextView) findViewById(R.id.yb6);
        this.tvSubTitle = textView;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, getClickListener());
        }
        this.tvCollectNum = (TextView) findViewById(R.id._1yp_res_0x7f0ab5a4);
        this.ivDialogBlurBg = (SmartImageView) findViewById(R.id.nrm);
        this.trackMask = findViewById(R.id._031_res_0x7f0ab031);
        this.lyCover = findViewById(R.id.p_2_res_0x7f0a6c5a);
        this.icCoverPlay = findViewById(R.id.mtp);
        this.dialogBg = findViewById(R.id.ix6);
        TextView musicNameView = getMusicNameView();
        if (musicNameView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(musicNameView, getClickListener());
        }
        this.commentListInfoView = (LunaGuideUseDialogCommentListView) findViewById(R.id.eai);
        DuxImageView duxImageView = (DuxImageView) findViewById(R.id.m_u_res_0x7f0a58fa);
        this.cancelButtonIcon = duxImageView;
        if (duxImageView != null) {
            ImageViewCompat.setImageTintList(duxImageView, ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.ConstTextInverse)));
        }
        LunaGuideUseDialogCommentListView lunaGuideUseDialogCommentListView = this.commentListInfoView;
        if (lunaGuideUseDialogCommentListView != null && (commentListAdapter = lunaGuideUseDialogCommentListView.getCommentListAdapter()) != null) {
            commentListAdapter.x = new ALambdaS982S0100000_46(this, 64);
        }
        this.tvRelationTag = (TextView) findViewById(R.id._25i_res_0x7f0abd03);
        int screenHeight = DeviceUtils.getScreenHeight(getContext());
        Window window = getWindow();
        if (window != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu)) != null) {
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.getLayoutParams();
            layoutParams.height = (int) (screenHeight * 0.68d);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById, layoutParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getGuideUseLunaData();
    }

    private final void bindTitle(final String str) {
        C2196331Aqq c2196331Aqq;
        ViewTreeObserver viewTreeObserver;
        C2196331Aqq c2196331Aqq2 = getConfig().LJIILJJIL;
        if ((c2196331Aqq2 != null && c2196331Aqq2.LIZ()) || ((c2196331Aqq = getConfig().LJIILJJIL) != null && c2196331Aqq.LJIIIZ == 1)) {
            this.globalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.08cm
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    TextView musicNameView = this.a.getMusicNameView();
                    if (musicNameView != null) {
                        String str2 = str;
                        GuideUseLunaNewStyle11Dialog guideUseLunaNewStyle11Dialog = this.a;
                        if (str2 != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(str2);
                            sb.append(' ');
                            spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb));
                        }
                        String string = C2199508co.LIZ(spannableStringBuilder, musicNameView.getPaint(), musicNameView.getMeasuredWidth(), musicNameView.getMaxLines(), 0, (int) UIUtils.dip2Px(musicNameView.getContext(), 20.0f)).toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(string);
                        Drawable drawable = ResourcesCompat.getDrawable(musicNameView.getResources(), R.drawable.__res_0x7f08273b, null);
                        if (drawable != null) {
                            drawable.setTint(ResourcesCompat.getColor(musicNameView.getResources(), R.color.ConstTextInverse, null));
                            drawable.setBounds(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            spannableStringBuilder2.setSpan(new ImageSpan(drawable, (int) UIUtils.dip2Px(musicNameView.getContext(), 4.0f)) { // from class: X.08bA
                                public final int a;
                                public final int b;
                                public final int c;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(drawable);
                                    Intrinsics.checkNotNullParameter(drawable, "drawable");
                                    this.a = i;
                                    this.b = 0;
                                    this.c = 0;
                                }

                                @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                                public final int getSize(Paint paint, CharSequence text, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
                                    Intrinsics.checkNotNullParameter(paint, "paint");
                                    Intrinsics.checkNotNullParameter(text, "text");
                                    return this.a + super.getSize(paint, text, i, i2, fontMetricsInt) + this.b;
                                }

                                @Override // android.text.style.DynamicDrawableSpan, android.text.style.ReplacementSpan
                                public final void draw(Canvas canvas, CharSequence text, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
                                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                                    Intrinsics.checkNotNullParameter(text, "text");
                                    Intrinsics.checkNotNullParameter(paint, "paint");
                                    Drawable drawable2 = getDrawable();
                                    Paint.FontMetricsInt fontMetricsInt = paint.getFontMetricsInt();
                                    int i6 = (((((fontMetricsInt.descent + i4) + i4) + fontMetricsInt.ascent) / 2) - (drawable2.getBounds().bottom / 2)) + this.c;
                                    canvas.save();
                                    canvas.translate(f + this.a, i6);
                                    drawable2.draw(canvas);
                                    canvas.restore();
                                }
                            }, spannableStringBuilder2.length() - 1, spannableStringBuilder2.length(), 33);
                        }
                        musicNameView.setText(spannableStringBuilder2);
                        musicNameView.setContentDescription(str2);
                        musicNameView.setMovementMethod(LinkMovementMethod.getInstance());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(musicNameView.getViewTreeObserver(), guideUseLunaNewStyle11Dialog.globalLayoutListener);
                    }
                }
            };
            TextView musicNameView = getMusicNameView();
            if (musicNameView != null && (viewTreeObserver = musicNameView.getViewTreeObserver()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this.globalLayoutListener);
                return;
            }
            return;
        }
        TextView musicNameView2 = getMusicNameView();
        if (musicNameView2 != null) {
            musicNameView2.setText(str);
        }
        TextView musicNameView3 = getMusicNameView();
        if (musicNameView3 != null) {
            musicNameView3.setContentDescription(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog
    public void initData(C2197541Asn config) {
        LunaGuideUseDialogCommentListView lunaGuideUseDialogCommentListView;
        String str;
        View view;
        Intrinsics.checkNotNullParameter(config, "config");
        C2198111Ati.LIZIZ(config, this.dialogBg, this.trackMask, getIvTrackCover(), this.ivDialogBlurBg);
        bindTitle(config.LIZIZ);
        C2196331Aqq c2196331Aqq = config.LJIILJJIL;
        if (c2196331Aqq != null && c2196331Aqq.LJIIIIZZ && c2196331Aqq.LJIIIZ == 2 && (view = this.icCoverPlay) != null) {
            view.setVisibility(0);
        }
        C2196331Aqq c2196331Aqq2 = config.LJIILJJIL;
        if (c2196331Aqq2 != null && (str = c2196331Aqq2.LIZIZ) != null) {
            TextView textView = this.tvArtistName;
            if (textView != null) {
                textView.setText(str);
            }
            TextView textView2 = this.tvArtistName;
            if (textView2 != null) {
                textView2.setContentDescription(str);
            }
        }
        String str2 = config.LIZJ;
        TextView textView3 = this.tvSubTitle;
        if (textView3 != null) {
            textView3.setText(str2);
        }
        TextView textView4 = this.tvSubTitle;
        if (textView4 != null) {
            textView4.setContentDescription(str2);
        }
        C2196351Aqs c2196351Aqs = config.LIZ;
        if (c2196351Aqs != null && c2196351Aqs.LJ && (lunaGuideUseDialogCommentListView = this.commentListInfoView) != null) {
            lunaGuideUseDialogCommentListView.LIZ(null);
        }
        super.initData(config);
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog
    public DialogTouchArea onTouchAreaClick(View view) {
        C2196331Aqq c2196331Aqq;
        DialogTouchArea dialogTouchAreaOnTouchAreaClick = super.onTouchAreaClick(view);
        if (dialogTouchAreaOnTouchAreaClick == null) {
            if (Intrinsics.areEqual(view, this.tvSubTitle)) {
                return DialogTouchArea.CommentSlogan;
            }
            if (Intrinsics.areEqual(view, getIvTrackCover())) {
                return DialogTouchArea.Cover;
            }
            if (Intrinsics.areEqual(view, getMusicNameView())) {
                C2196331Aqq c2196331Aqq2 = getConfig().LJIILJJIL;
                if (c2196331Aqq2 != null && c2196331Aqq2.LJIIIIZZ && (c2196331Aqq = getConfig().LJIILJJIL) != null && c2196331Aqq.LJIIIZ == 1) {
                    return DialogTouchArea.ListenInAwemeTitle;
                }
                return DialogTouchArea.Title;
            }
            return null;
        }
        return dialogTouchAreaOnTouchAreaClick;
    }

    @Override // com.ss.android.ugc.aweme.dsp.luna.BaseGuideUseLunaNewStyleDialog
    public void onGuideUseDialogInfoLoadSuccess(GuideUseLunaDialogInfoResponse info) throws Resources.NotFoundException {
        LunaGuideUseDialogCommentListView lunaGuideUseDialogCommentListView;
        Integer collectedCount;
        String string;
        String friendUsedInfo;
        C2196351Aqs c2196351Aqs;
        C2196321Aqp c2196321Aqp;
        Intrinsics.checkNotNullParameter(info, "info");
        C2196351Aqs c2196351Aqs2 = getConfig().LIZ;
        if ((c2196351Aqs2 == null || !c2196351Aqs2.LJ) && (lunaGuideUseDialogCommentListView = this.commentListInfoView) != null) {
            lunaGuideUseDialogCommentListView.LIZ(info);
        }
        GuideUseLunaDialogUserRelation userRelationInfo = info.getUserRelationInfo();
        if (userRelationInfo != null && (friendUsedInfo = userRelationInfo.getFriendUsedInfo()) != null && (c2196351Aqs = getConfig().LIZ) != null && c2196351Aqs.LIZLLL) {
            TextView textView = this.tvRelationTag;
            if (textView != null) {
                textView.setVisibility(0);
            }
            TextView textView2 = this.tvRelationTag;
            if (textView2 != null) {
                textView2.setText(friendUsedInfo);
            }
            TextView textView3 = this.tvRelationTag;
            if (textView3 != null) {
                textView3.setContentDescription(friendUsedInfo);
            }
            MusicLoggerUtil.LJJIL(DialogElement.SocialInfo, getConfig().LJIIIZ, getConfig().LJIJJ);
            C2196311Aqo c2196311Aqo = getConfig().LJIIIZ;
            if (c2196311Aqo != null && (c2196321Aqp = c2196311Aqo.LIZ) != null) {
                c2196321Aqp.LJIIL = ProfileManager.VERSION;
            }
        }
        SingleSongInfo singleSongInfo = info.getSingleSongInfo();
        if (singleSongInfo != null && (collectedCount = singleSongInfo.getCollectedCount()) != null) {
            int iIntValue = collectedCount.intValue();
            TextView textView4 = this.tvCollectNum;
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            TextView textView5 = this.tvCollectNum;
            String string2 = null;
            if (textView5 != null) {
                Resources resources = getContext().getResources();
                if (resources != null) {
                    string = resources.getString(R.string.__res_0x7f115c0a, C2198111Ati.LIZ(iIntValue));
                } else {
                    string = null;
                }
                textView5.setText(string);
            }
            TextView textView6 = this.tvCollectNum;
            if (textView6 != null) {
                Resources resources2 = getContext().getResources();
                if (resources2 != null) {
                    string2 = resources2.getString(R.string.__res_0x7f115c0a, C2198111Ati.LIZ(iIntValue));
                }
                textView6.setContentDescription(string2);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuideUseLunaNewStyle11Dialog(Context context, final C2197541Asn config) {
        super(context, config);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        this.downLoadBtnType = ILunaDownloadButton.GuideSceneStyle.MINI_BOTTOM_BAR;
        this.clickListener = new DebounceOnClickListener() { // from class: X.1Asr
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                C2196351Aqs c2196351Aqs;
                if (Intrinsics.areEqual(view, this.a.getMDownloadButton())) {
                    this.a.onDownloadButtonClick(view);
                } else if (Intrinsics.areEqual(view, this.a.getMusicNameView())) {
                    C2196331Aqq c2196331Aqq = config.LJIILJJIL;
                    if (c2196331Aqq != null && c2196331Aqq.LJIIIZ == 1) {
                        this.a.onMiniLunaEntranceClick();
                    }
                } else if (Intrinsics.areEqual(view, this.a.getIvTrackCover())) {
                    C2196331Aqq c2196331Aqq2 = config.LJIILJJIL;
                    if (c2196331Aqq2 != null && c2196331Aqq2.LJIIIZ == 2) {
                        this.a.onMiniLunaEntranceClick();
                    }
                } else if (Intrinsics.areEqual(view, this.a.tvSubTitle) && (c2196351Aqs = config.LIZ) != null && c2196351Aqs.LJII) {
                    GuideUseLunaNewStyle11Dialog guideUseLunaNewStyle11Dialog = this.a;
                    guideUseLunaNewStyle11Dialog.doDiversionAction("comment_slogan", guideUseLunaNewStyle11Dialog.getDefaultDiversionSongData());
                }
                DialogTouchArea dialogTouchAreaOnTouchAreaClick = this.a.onTouchAreaClick(view);
                if (dialogTouchAreaOnTouchAreaClick != null) {
                    BaseGuideUseLunaNewStyleDialog.updateTouchAreaThenLog$default(this.a, config.LJIJJ, dialogTouchAreaOnTouchAreaClick, null, 2, null);
                }
            }
        };
    }
}
