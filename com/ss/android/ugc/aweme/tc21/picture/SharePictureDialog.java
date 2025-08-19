package com.ss.android.ugc.aweme.tc21.picture;

import X.C0XDT;
import X.C0XDU;
import X.C1102804Cx;
import X.C20670815nr;
import X.C20712915ue;
import X.C20713515uk;
import X.InterfaceC1147480frD;
import X.InterfaceC20693515rW;
import Y.ACListenerS79S0100000_42;
import Y.ACallableS130S0200000_37;
import Y.AContinuationS687S0100000_42;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.googlecode.mp4parser.boxes.apple.TrackLoadSettingsAtom;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.share.utils.ShareManager;
import com.ss.android.ugc.aweme.tc21.BaseShareDialog;
import com.ss.android.ugc.aweme.tc21.view.ShareChannelButton;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.Arrays;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes38.dex */
public final class SharePictureDialog extends BaseShareDialog {
    public static final C20713515uk Companion = new Object() { // from class: X.15uk
    };
    public ImageView contentImageView;
    public String mActivityInfo;
    public boolean mImagesLoadSuccess;
    public HashMap<String, String> mJsonMob;
    public C0XDU mQrShareHolder;
    public String mShareFailMsg;
    public InterfaceC1147480frD mShareItem;
    public String mSharePlatform;
    public String mShareScene;
    public int mShareType;
    public ShareChannelButton shareButton;
    public InterfaceC20693515rW shareListener;
    public DmtStatusView statusView;
    public DmtTextView subTitleView;
    public DmtTextView titleView;

    @Override // com.ss.android.ugc.aweme.tc21.BaseShareDialog
    public int getContentView() {
        return R.layout.__res_0x7f0d33a3;
    }

    @Override // com.ss.android.ugc.aweme.tc21.BaseShareDialog
    public boolean isCanceledOnTouchOutside() {
        return false;
    }

    private final void hideLoading() {
        DmtStatusView dmtStatusView = this.statusView;
        ShareChannelButton shareChannelButton = null;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        dmtStatusView.setVisibility(8);
        ShareChannelButton shareChannelButton2 = this.shareButton;
        if (shareChannelButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shareButton");
        } else {
            shareChannelButton = shareChannelButton2;
        }
        shareChannelButton.setEnable(true);
    }

    private final void showLoading() {
        DmtStatusView dmtStatusView = this.statusView;
        ShareChannelButton shareChannelButton = null;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        dmtStatusView.showLoading();
        ShareChannelButton shareChannelButton2 = this.shareButton;
        if (shareChannelButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shareButton");
        } else {
            shareChannelButton = shareChannelButton2;
        }
        shareChannelButton.setEnable(false);
    }

    @Override // com.ss.android.ugc.aweme.tc21.BaseShareDialog
    public void onClose() {
        String str;
        if (this.mImagesLoadSuccess) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        C20712915ue.LIZ(str, "close", this.mJsonMob);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        if (StringUtilsKt.isNonNullOrEmpty(this.mShareFailMsg)) {
            InterfaceC20693515rW interfaceC20693515rW = this.shareListener;
            if (interfaceC20693515rW != null) {
                interfaceC20693515rW.onFail(this.mShareFailMsg);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SharePictureDialog, dismiss, ");
            sb.append(this.mShareFailMsg);
            CrashlyticsWrapper.log(4, "ShareActivity", StringBuilderCache.release(sb));
            return;
        }
        InterfaceC20693515rW interfaceC20693515rW2 = this.shareListener;
        if (interfaceC20693515rW2 != null) {
            interfaceC20693515rW2.onCancel();
        }
        CrashlyticsWrapper.log(4, "ShareActivity", "SharePictureDialog, cancel");
    }

    @Override // com.ss.android.ugc.aweme.tc21.BaseShareDialog
    public void initView() throws Throwable {
        super.initView();
        View viewFindViewById = findViewById(R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.titleView = (DmtTextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.uwp);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.subTitleView = (DmtTextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.j7v);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.contentImageView = (ImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.uje);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        DmtStatusView dmtStatusView = (DmtStatusView) viewFindViewById4;
        this.statusView = dmtStatusView;
        ShareChannelButton shareChannelButton = null;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(getContext()));
        View viewFindViewById5 = findViewById(R.id.share_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        ShareChannelButton shareChannelButton2 = (ShareChannelButton) viewFindViewById5;
        this.shareButton = shareChannelButton2;
        if (shareChannelButton2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shareButton");
        } else {
            shareChannelButton = shareChannelButton2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(shareChannelButton, new ACListenerS79S0100000_42(this, 72));
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.mQrShareHolder = new C0XDU(context);
        showLoading();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SharePictureDialog(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, android.graphics.Bitmap] */
    public final void saveBitmapAndJumpToApp(View view) {
        CrashlyticsWrapper.log(4, "ShareActivity", "SharePictureDialog, start save bitmap");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = C20670815nr.LIZIZ(view.getHeight(), view);
        Task.callInBackground(new ACallableS130S0200000_37(objectRef, this, 9)).continueWith(new AContinuationS687S0100000_42(this, 11), Task.UI_THREAD_EXECUTOR);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setContentImage(android.view.View r12) throws android.content.res.Resources.NotFoundException {
        /*
            r11 = this;
            com.bytedance.ies.ugc.appcontext.AppContextManager r5 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r1 = r5.getApplicationContext()
            r0 = 1141424128(0x4408c000, float:547.0)
            int r0 = X.C1102804Cx.LIZ(r1, r0)
            android.graphics.Bitmap r1 = X.C20670815nr.LIZIZ(r0, r12)
            android.content.Context r0 = r5.getApplicationContext()
            android.content.res.Resources r0 = r0.getResources()
            androidx.core.graphics.drawable.RoundedBitmapDrawable r1 = androidx.core.graphics.drawable.RoundedBitmapDrawableFactory.create(r0, r1)
            android.content.Context r0 = r5.getApplicationContext()
            r4 = 1098907648(0x41800000, float:16.0)
            int r0 = X.C1102804Cx.LIZ(r0, r4)
            float r0 = (float) r0
            r1.setCornerRadius(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            android.graphics.Bitmap r3 = X.C2293861Ejl.LJ(r1)
            r8 = 0
            if (r3 == 0) goto L9b
            android.content.Context r0 = r5.getApplicationContext()
            android.content.res.Resources r1 = r0.getResources()
            r0 = 2131101551(0x7f06076f, float:1.7815515E38)
            int r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(r1, r0)
            android.content.Context r0 = r5.getApplicationContext()
            int r0 = X.C1102804Cx.LIZ(r0, r4)
            float r9 = (float) r0
            boolean r0 = X.C2293861Ejl.LJIIIZ(r3)
            if (r0 != 0) goto L9b
            android.graphics.Bitmap$Config r0 = r3.getConfig()
            r7 = 1
            android.graphics.Bitmap r10 = r3.copy(r0, r7)
            int r1 = r10.getWidth()
            int r6 = r10.getHeight()
            android.graphics.Canvas r5 = new android.graphics.Canvas
            r5.<init>(r10)
            android.graphics.Paint r4 = new android.graphics.Paint
            r4.<init>(r7)
            r4.setColor(r2)
            android.graphics.Paint$Style r0 = android.graphics.Paint.Style.STROKE
            r4.setStyle(r0)
            r0 = 2
            float r0 = (float) r0
            r4.setStrokeWidth(r0)
            android.graphics.RectF r3 = new android.graphics.RectF
            float r2 = (float) r7
            int r1 = r1 - r7
            float r1 = (float) r1
            int r6 = r6 - r7
            float r0 = (float) r6
            r3.<init>(r2, r2, r1, r0)
            r5.drawRoundRect(r3, r9, r9, r4)
        L88:
            android.widget.ImageView r0 = r11.contentImageView
            if (r0 != 0) goto L99
            java.lang.String r0 = "contentImageView"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        L91:
            android.graphics.drawable.Drawable r0 = X.C2293861Ejl.LIZ(r10)
            r8.setImageDrawable(r0)
            return
        L99:
            r8 = r0
            goto L91
        L9b:
            r10 = r8
            goto L88
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tc21.picture.SharePictureDialog.setContentImage(android.view.View):void");
    }

    public final void setImageLoadResult(boolean z) throws Resources.NotFoundException {
        hideLoading();
        this.mImagesLoadSuccess = z;
        ShareChannelButton shareChannelButton = this.shareButton;
        ShareChannelButton shareChannelButton2 = null;
        C0XDU c0xdu = null;
        if (shareChannelButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shareButton");
            shareChannelButton = null;
        }
        BaseShareDialog.viewPressedAlpha$default(this, shareChannelButton, 0.0f, 0.0f, 6, null);
        ShareChannelButton shareChannelButton3 = this.shareButton;
        if (shareChannelButton3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shareButton");
            shareChannelButton3 = null;
        }
        LinearLayout linearLayout = shareChannelButton3.a;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llbackground");
            linearLayout = null;
        }
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        linearLayout.setBackground(appContextManager.getApplicationContext().getResources().getDrawable(R.drawable.__res_0x7f085a33));
        if (z) {
            C20712915ue.LIZIZ(ProfileManager.VERSION, this.mJsonMob);
            C0XDU c0xdu2 = this.mQrShareHolder;
            if (c0xdu2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mQrShareHolder");
            } else {
                c0xdu = c0xdu2;
            }
            setContentImage(c0xdu.LIZ());
        } else {
            C20712915ue.LIZIZ("0", this.mJsonMob);
            ImageView imageView = this.contentImageView;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentImageView");
                imageView = null;
            }
            imageView.setImageDrawable(appContextManager.getApplicationContext().getResources().getDrawable(R.drawable.__res_0x7f085983));
            ShareChannelButton shareChannelButton4 = this.shareButton;
            if (shareChannelButton4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shareButton");
            } else {
                shareChannelButton2 = shareChannelButton4;
            }
            shareChannelButton2.getTextView().setText(appContextManager.getApplicationContext().getResources().getText(R.string.__res_0x7f11806f));
            C20712915ue.LIZJ(TrackLoadSettingsAtom.TYPE, GeckoXAdapter.INVALID_BUCKET_ID, "1001", "picture_dialog");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SharePictureDialog, ImageLoadResult: ");
        sb.append(z);
        CrashlyticsWrapper.log(4, "ShareActivity", StringBuilderCache.release(sb));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharePictureDialog(Context context, InterfaceC20693515rW interfaceC20693515rW) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.shareListener = interfaceC20693515rW;
        this.mShareType = 3;
        this.mShareFailMsg = "";
        this.mShareScene = "";
        this.mJsonMob = new HashMap<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.15uj] */
    private final void updateView(String str, String str2, String shareDesc, String picInfo) {
        int i;
        CrashlyticsWrapper.log(4, "ShareActivity", "SharePictureDialog, update view");
        C0XDU c0xdu = this.mQrShareHolder;
        C0XDU c0xdu2 = c0xdu;
        if (c0xdu == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mQrShareHolder");
            c0xdu2 = 0;
        }
        ?? r4 = new C0XDT() { // from class: X.15uj
            @Override // X.C0XDT
            public final void onFail() throws Resources.NotFoundException {
                this.LIZ.setImageLoadResult(false);
            }

            @Override // X.C0XDT
            public final void onSuccess() throws Resources.NotFoundException {
                this.LIZ.setImageLoadResult(true);
            }
        };
        c0xdu2.getClass();
        Intrinsics.checkNotNullParameter(picInfo, "picInfo");
        ImageInfo imageInfo = (ImageInfo) GsonUtil.fromJson(picInfo, ImageInfo.class);
        DmtTextView dmtTextView = c0xdu2.LJ;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shareNameView");
            dmtTextView = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('@');
        sb.append(imageInfo.getNick_name());
        dmtTextView.setText(StringBuilderCache.release(sb));
        if (StringUtilsKt.isNonNullOrEmpty(imageInfo.getNick_name())) {
            DmtTextView dmtTextView2 = c0xdu2.LJ;
            if (dmtTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shareNameView");
                dmtTextView2 = null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('@');
            sb2.append(imageInfo.getNick_name());
            dmtTextView2.setText(StringBuilderCache.release(sb2));
        }
        DmtTextView dmtTextView3 = c0xdu2.LJFF;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleView");
            dmtTextView3 = null;
        }
        dmtTextView3.setText(imageInfo.getContent());
        Intrinsics.checkNotNull(imageInfo);
        ViewInfo save_element = imageInfo.getSave_element();
        if (save_element != null) {
            LayoutStyle logo = save_element.getLogo();
            if (logo != null) {
                ImageView imageView = c0xdu2.LIZJ;
                if (imageView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("logoView");
                    imageView = null;
                }
                C0XDU.LIZLLL(logo, imageView);
            }
            LayoutStyle avatar = save_element.getAvatar();
            if (avatar != null) {
                ImageView imageView2 = c0xdu2.LIZLLL;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("shareHeaderView");
                    imageView2 = null;
                }
                C0XDU.LIZLLL(avatar, imageView2);
            }
            LayoutStyle name = save_element.getName();
            if (name != null) {
                DmtTextView dmtTextView4 = c0xdu2.LJ;
                if (dmtTextView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("shareNameView");
                    dmtTextView4 = null;
                }
                C0XDU.LIZLLL(name, dmtTextView4);
                DmtTextView dmtTextView5 = c0xdu2.LJ;
                if (dmtTextView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("shareNameView");
                    dmtTextView5 = null;
                }
                dmtTextView5.setTextSize(0, C1102804Cx.LIZ(AppContextManager.INSTANCE.getApplicationContext(), name.getFont()));
                if (StringUtilsKt.isNonNullOrEmpty(name.getTextColor())) {
                    try {
                        DmtTextView dmtTextView6 = c0xdu2.LJ;
                        if (dmtTextView6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("shareNameView");
                            dmtTextView6 = null;
                        }
                        dmtTextView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(name.getTextColor()));
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tc.pic8.qrs", "upiclay", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }
            LayoutStyle desc = save_element.getDesc();
            if (desc != null) {
                DmtTextView dmtTextView7 = c0xdu2.LJFF;
                if (dmtTextView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleView");
                    dmtTextView7 = null;
                }
                C0XDU.LIZLLL(desc, dmtTextView7);
                DmtTextView dmtTextView8 = c0xdu2.LJFF;
                if (dmtTextView8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleView");
                    dmtTextView8 = null;
                }
                dmtTextView8.setTextSize(0, C1102804Cx.LIZ(AppContextManager.INSTANCE.getApplicationContext(), desc.getFont()));
                if (StringUtilsKt.isNonNullOrEmpty(desc.getTextColor())) {
                    try {
                        DmtTextView dmtTextView9 = c0xdu2.LJFF;
                        if (dmtTextView9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("titleView");
                            dmtTextView9 = null;
                        }
                        dmtTextView9.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(desc.getTextColor()));
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.tc.pic8.qrs", "upiclay", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                }
            }
            LayoutStyle line = save_element.getLine();
            if (line != null) {
                LinearLayout linearLayout = c0xdu2.LJI;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("guidesLayoutView");
                    linearLayout = null;
                }
                C0XDU.LIZLLL(line, linearLayout);
                DmtTextView dmtTextView10 = c0xdu2.LJIIIIZZ;
                if (dmtTextView10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("guideView1");
                    dmtTextView10 = null;
                }
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                dmtTextView10.setTextSize(0, C1102804Cx.LIZ(appContextManager.getApplicationContext(), line.getFont()));
                DmtTextView dmtTextView11 = c0xdu2.LJIIIZ;
                if (dmtTextView11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("guideView2");
                    dmtTextView11 = null;
                }
                dmtTextView11.setTextSize(0, C1102804Cx.LIZ(appContextManager.getApplicationContext(), line.getFont()));
                DmtTextView dmtTextView12 = c0xdu2.LJIIJ;
                if (dmtTextView12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("guideView3");
                    dmtTextView12 = null;
                }
                dmtTextView12.setTextSize(0, C1102804Cx.LIZ(appContextManager.getApplicationContext(), line.getFont()));
                if (StringUtilsKt.isNonNullOrEmpty(line.getTextColor())) {
                    try {
                        DmtTextView dmtTextView13 = c0xdu2.LJIIIIZZ;
                        if (dmtTextView13 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("guideView1");
                            dmtTextView13 = null;
                        }
                        dmtTextView13.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(line.getTextColor()));
                        DmtTextView dmtTextView14 = c0xdu2.LJIIIZ;
                        if (dmtTextView14 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("guideView2");
                            dmtTextView14 = null;
                        }
                        dmtTextView14.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(line.getTextColor()));
                        DmtTextView dmtTextView15 = c0xdu2.LJIIJ;
                        if (dmtTextView15 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("guideView3");
                            dmtTextView15 = null;
                        }
                        dmtTextView15.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(line.getTextColor()));
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.tc.pic8.qrs", "upiclay", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th3));
                    }
                }
                LinearLayout linearLayout2 = c0xdu2.LJI;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("guidesLayoutView");
                    linearLayout2 = null;
                }
                if (line.getAlignment() == 1) {
                    i = 17;
                } else {
                    i = 3;
                }
                linearLayout2.setGravity(i);
            }
            LayoutStyle qrcode = save_element.getQrcode();
            if (qrcode != null) {
                ImageView imageView3 = c0xdu2.LJII;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("qrCodeView");
                    imageView3 = null;
                }
                C0XDU.LIZLLL(qrcode, imageView3);
            }
        }
        String hidden_watermark_info = imageInfo.getHidden_watermark_info();
        Intrinsics.checkNotNullParameter(hidden_watermark_info, "<set-?>");
        c0xdu2.LJIILLIIL = hidden_watermark_info;
        if (StringUtilsKt.isNonNullOrEmpty(imageInfo.getBackground_pic())) {
            String background_pic = imageInfo.getBackground_pic();
            ImageView imageView4 = c0xdu2.LIZIZ;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("backgroundView");
                imageView4 = null;
            }
            c0xdu2.LIZJ(background_pic, imageView4, "background", r4);
        } else {
            c0xdu2.LJIIJJI = true;
        }
        if (StringUtilsKt.isNonNullOrEmpty(imageInfo.getLogo_url())) {
            String logo_url = imageInfo.getLogo_url();
            ImageView imageView5 = c0xdu2.LIZJ;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("logoView");
                imageView5 = null;
            }
            c0xdu2.LIZJ(logo_url, imageView5, "logo", r4);
        }
        if (StringUtilsKt.isNonNullOrEmpty(imageInfo.getAvatar())) {
            String avatar2 = imageInfo.getAvatar();
            ImageView imageView6 = c0xdu2.LIZLLL;
            if (imageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shareHeaderView");
                imageView6 = null;
            }
            c0xdu2.LIZJ(avatar2, imageView6, "avatar", r4);
        } else {
            c0xdu2.LJIIL = true;
        }
        if (StringUtilsKt.isNonNullOrEmpty(imageInfo.getQrcode())) {
            String qrcode2 = imageInfo.getQrcode();
            ImageView imageView7 = c0xdu2.LJII;
            if (imageView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("qrCodeView");
                imageView7 = null;
            }
            c0xdu2.LIZJ(qrcode2, imageView7, "qrcode", r4);
        } else {
            c0xdu2.LJIILIIL = true;
        }
        DmtTextView dmtTextView16 = c0xdu2.LJIIIIZZ;
        if (dmtTextView16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guideView1");
            dmtTextView16 = null;
        }
        String guide_text1 = imageInfo.getGuide_text1();
        if (StringUtilsKt.isNonNullOrEmpty(guide_text1)) {
            dmtTextView16.setText(guide_text1);
        } else {
            dmtTextView16.setVisibility(8);
        }
        DmtTextView dmtTextView17 = c0xdu2.LJIIIZ;
        if (dmtTextView17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guideView2");
            dmtTextView17 = null;
        }
        String guide_text2 = imageInfo.getGuide_text2();
        if (StringUtilsKt.isNonNullOrEmpty(guide_text2)) {
            dmtTextView17.setText(guide_text2);
        } else {
            dmtTextView17.setVisibility(8);
        }
        DmtTextView dmtTextView18 = c0xdu2.LJIIJ;
        if (dmtTextView18 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guideView3");
            dmtTextView18 = null;
        }
        String guide_text3 = imageInfo.getGuide_text3();
        if (StringUtilsKt.isNonNullOrEmpty(guide_text3)) {
            dmtTextView18.setText(guide_text3);
        } else {
            dmtTextView18.setVisibility(8);
        }
        DmtTextView dmtTextView19 = this.titleView;
        if (dmtTextView19 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleView");
            dmtTextView19 = null;
        }
        dmtTextView19.setText(str);
        DmtTextView dmtTextView20 = this.subTitleView;
        if (dmtTextView20 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("subTitleView");
            dmtTextView20 = null;
        }
        dmtTextView20.setText(str2);
        ShareChannelButton shareChannelButton = this.shareButton;
        if (shareChannelButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shareButton");
            shareChannelButton = null;
        }
        String channelKey = this.mSharePlatform;
        if (channelKey == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSharePlatform");
            channelKey = null;
        }
        InterfaceC1147480frD interfaceC1147480frD = this.mShareItem;
        if (interfaceC1147480frD == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mShareItem");
            interfaceC1147480frD = null;
        }
        String displayName = interfaceC1147480frD.getDisplayName();
        Intrinsics.checkNotNullExpressionValue(displayName, "getDisplayName(...)");
        shareChannelButton.getClass();
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(shareDesc, "shareDesc");
        ImageView imageView8 = shareChannelButton.b;
        if (imageView8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iconView");
            imageView8 = null;
        }
        imageView8.setImageResource(C20670815nr.LIZ(channelKey));
        if (shareDesc.length() == 0) {
            shareChannelButton.getTextView().setText(shareChannelButton.getResources().getString(R.string.__res_0x7f118067, displayName));
            return;
        }
        DmtTextView textView = shareChannelButton.getTextView();
        String str3 = String.format(shareDesc, Arrays.copyOf(new Object[]{displayName}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        textView.setText(str3);
    }

    public final void setData(int i, String title, String subtitle, String shareDesc, String sharePlatform, String shareScene, String activityInfo, String picInfo, HashMap<String, String> jsonMob) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(shareDesc, "shareDesc");
        Intrinsics.checkNotNullParameter(sharePlatform, "sharePlatform");
        Intrinsics.checkNotNullParameter(shareScene, "shareScene");
        Intrinsics.checkNotNullParameter(activityInfo, "activityInfo");
        Intrinsics.checkNotNullParameter(picInfo, "picInfo");
        Intrinsics.checkNotNullParameter(jsonMob, "jsonMob");
        this.mShareType = i;
        this.mSharePlatform = sharePlatform;
        this.mActivityInfo = activityInfo;
        this.mShareScene = shareScene;
        ShareManager shareManagerInst = ShareManager.inst();
        String str = this.mSharePlatform;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSharePlatform");
            str = null;
        }
        InterfaceC1147480frD shareItem = shareManagerInst.getShareItem(str);
        Intrinsics.checkNotNullExpressionValue(shareItem, "getShareItem(...)");
        this.mShareItem = shareItem;
        this.mJsonMob = jsonMob;
        updateView(title, subtitle, shareDesc, picInfo);
        CrashlyticsWrapper.log(4, "ShareActivity", "SharePictureDialog show");
    }
}
