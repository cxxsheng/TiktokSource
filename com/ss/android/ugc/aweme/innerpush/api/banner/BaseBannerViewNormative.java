package com.ss.android.ugc.aweme.innerpush.api.banner;

import X.C0XNL;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushOptExp;
import com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushServiceHandler;
import com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMobParams;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushTemplateInfo;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushUIInfo;
import com.ss.android.ugc.aweme.innerpush.api.model.NormativeBannerBuildParams;
import com.ss.android.ugc.aweme.innerpush.api.model.NormativeBannerMobParams;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public abstract class BaseBannerViewNormative extends BaseBannerView {
    public boolean bannerShow;
    public boolean hasContentAdded;
    public final IInnerPushHandler innerPushHandler;
    public Function3<? super View, ? super View, ? super View, Unit> mAction1Listener;
    public Function0<Unit> mAction2Listener;
    public double mAvatarCustomML;
    public View mAvatarCustomView;
    public final BannerImgRes mAvatarIconImgRes;
    public final BannerImgRes mAvatarLeftImgRes;
    public final BannerImgRes mAvatarRightImgRes;
    public final BannerImgRes mAvatarSmallIconImgRes;
    public boolean mAvatarSmallIconPaintGreen;
    public String mAvatarStyle;
    public String mBannerStyle;
    public ChatIconRes mChatIcon;
    public ChatIconRes mChatIcon2;
    public boolean mCheckDescriptionEmoji;
    public boolean mCheckTailTextEmoji;
    public Function0<Unit> mCloseListener;
    public CharSequence mDescription;
    public CharSequence mDescriptionFirst;
    public String mDescriptionIcon;
    public boolean mEmphasizedButton;
    public boolean mEmphasizedButtonExternal;
    public final int[] mFirstLineOrder;
    public String mNameTag;
    public BannerColorRes mNameTagBgColor;
    public BannerColorRes mNameTagTextColor;
    public final int[] mSecondLineOrder;
    public boolean mTailArrow;
    public BannerColorRes mTailCircleLayerBgColorInt;
    public final BannerImgRes mTailCircleLayerImgRes;
    public final BannerImgRes mTailCoverImgRes;
    public final BannerImgRes mTailLeftImgRes;
    public final BannerImgRes mTailRightImgRes;
    public CharSequence mTailText;
    public BannerImgRes mTailTextImg;
    public String mTitle;
    public String mTitleSecond;
    public NormativeBannerMobParams packedMobParams;
    public Map<MobExtraType, Map<String, String>> tempMobParams;
    public InnerPushUIInfo uiInfo;

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[MobExtraType.values().length];
            try {
                iArr[MobExtraType.GENERAL.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.api.ban.BaseBannerViewNormative$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[MobExtraType.SHOW.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.inn.api.ban.BaseBannerViewNormative$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[MobExtraType.CLICK.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.inn.api.ban.BaseBannerViewNormative$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[MobExtraType.CLICK_DETAIL.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.inn.api.ban.BaseBannerViewNormative$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[MobExtraType.CLICK_OTHERS.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.inn.api.ban.BaseBannerViewNormative$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[MobExtraType.SLIDE_UP.ordinal()] = 6;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.s.a.u.aw.inn.api.ban.BaseBannerViewNormative$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[MobExtraType.CLOSE.ordinal()] = 7;
            } catch (NoSuchFieldError e7) {
                CatcherTrace.reportThrowable(e7, "c.s.a.u.aw.inn.api.ban.BaseBannerViewNormative$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public abstract void bindBannerContent(BannerInfo bannerInfo);

    public boolean com_ss_android_ugc_aweme_innerpush_api_banner_BaseBannerViewNormative__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public abstract Function0<Unit> getMRootViewClickListener();

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_innerpush_api_banner_BaseBannerViewNormative_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public abstract NormativeBannerMobParams providerMobParams();

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void setActionListener(Function1<? super Integer, Unit> function1) {
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public BannerViewStyle getBannerViewStyle() {
        return BannerViewStyle.PUSH;
    }

    public final IInnerPushHandler getInnerPushHandler() {
        return this.innerPushHandler;
    }

    public final InnerPushUIInfo getUiInfo() {
        return this.uiInfo;
    }

    private final Function1<Boolean, Unit> assembleCloseListener() {
        return new ALambdaS932S0100000_48(this, 238);
    }

    private final void clearTailTextAndArrow() {
        this.mTailText = "";
        this.mTailArrow = false;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onSlidePullDown() {
        logInnerPushEvent("click_pull");
    }

    private final void checkAndRefreshContentView() {
        if (!this.hasContentAdded) {
            return;
        }
        ThreadUtils.runOnUiThread(new Runnable() { // from class: com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative.checkAndRefreshContentView.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BaseBannerViewNormative baseBannerViewNormative = BaseBannerViewNormative.this;
                if (!baseBannerViewNormative.hasContentAdded) {
                    return;
                }
                baseBannerViewNormative.addContentView();
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowShow() {
        if (!this.bannerShow) {
            logInnerPushEvent("show");
        }
        this.bannerShow = true;
    }

    public final void clearAvatarIconImgRes() {
        this.mAvatarIconImgRes.setUrl("");
        this.mAvatarIconImgRes.setUrlModel(null);
        this.mAvatarIconImgRes.setResID(-1);
        checkAndRefreshContentView();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void applyEmphasizedButton() {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler r1 = r6.innerPushHandler
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
            r4 = 1
            if (r0 == 0) goto L18
            com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler r1 = (com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler) r1
            java.lang.String r1 = r1.imcGroup()
            java.lang.String r0 = "immessage"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L18
            r6.mEmphasizedButton = r4
            return
        L18:
            boolean r0 = r6.mEmphasizedButtonExternal
            if (r0 == 0) goto L1f
            r6.mEmphasizedButton = r4
            return
        L1f:
            com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushEmphasizedButtonGroupExp r0 = com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushEmphasizedButtonGroupExp.INSTANCE
            com.ss.android.ugc.aweme.innerpush.api.ab.EmphasizedButtonGroup r5 = r0.getValue()
            java.lang.Integer r0 = r5.getApplyForAll()
            if (r0 == 0) goto L34
            int r0 = r0.intValue()
            if (r0 != r4) goto L34
            r6.mEmphasizedButton = r4
            return
        L34:
            java.lang.Integer r0 = r5.getPattern()
            r2 = 0
            if (r0 == 0) goto L4b
            java.lang.Integer r0 = r5.getPattern()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.intValue()
            if (r0 >= 0) goto L4b
            r6.mEmphasizedButton = r2
            return
        L4b:
            com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler r1 = r6.innerPushHandler
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler
            if (r0 == 0) goto L99
            com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler r1 = (com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler) r1
            com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage r0 = r1.getLastShowMsg()
            if (r0 == 0) goto La4
            com.ss.android.ugc.aweme.innerpush.api.model.InnerPushTemplateInfo r0 = r0.getTemplateInfo()
            if (r0 == 0) goto La4
            java.lang.String r3 = r0.getGroupTag()
        L63:
            if (r3 == 0) goto La4
            java.util.List r0 = r5.getList()
            if (r0 == 0) goto L97
            java.util.Iterator r2 = r0.iterator()
        L6f:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L97
            java.lang.Object r1 = r2.next()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r0 == 0) goto L6f
            if (r1 == 0) goto L97
            r1 = 1
        L82:
            java.lang.Integer r0 = r5.getPattern()
            if (r0 == 0) goto L95
            int r0 = r0.intValue()
            if (r0 != 0) goto L95
            r0 = 1
        L8f:
            if (r1 == r0) goto L92
            r4 = 0
        L92:
            r6.mEmphasizedButton = r4
            return
        L95:
            r0 = 0
            goto L8f
        L97:
            r1 = 0
            goto L82
        L99:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler
            if (r0 == 0) goto La4
            com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler r1 = (com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler) r1
            java.lang.String r3 = r1.imcGroup()
            goto L63
        La4:
            r6.mEmphasizedButton = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative.applyEmphasizedButton():void");
    }

    private final NormativeBannerMobParams assembleMobParams() {
        Map<String, String> closeParams;
        Map<String, String> slideUpParams;
        Map<String, String> clickOthersParams;
        Map<String, String> clickDetailParams;
        Map<String, String> clickParams;
        Map<String, String> showParams;
        Map<String, String> generalParams;
        try {
            NormativeBannerMobParams normativeBannerMobParamsProviderMobParams = providerMobParams();
            normativeBannerMobParamsProviderMobParams.setBannerCenterRequestId(getInnerPushRequestId());
            if (normativeBannerMobParamsProviderMobParams.getInnerPushMessage() == null) {
                IInnerPushHandler iInnerPushHandler = this.innerPushHandler;
                if (iInnerPushHandler instanceof AbsBaseInnerPushHandler) {
                    normativeBannerMobParamsProviderMobParams.setInnerPushMessage(((AbsBaseInnerPushHandler) iInnerPushHandler).getLastShowMsg());
                }
            }
            if (this.innerPushHandler instanceof LocalBaseInnerPushHandler) {
                normativeBannerMobParamsProviderMobParams.getGeneralParams().put("template_id", String.valueOf(((LocalBaseInnerPushHandler) this.innerPushHandler).templateID()));
                normativeBannerMobParamsProviderMobParams.getGeneralParams().put("group_tag", ((LocalBaseInnerPushHandler) this.innerPushHandler).imcGroup());
                normativeBannerMobParamsProviderMobParams.getGeneralParams().put("type_tag", ((LocalBaseInnerPushHandler) this.innerPushHandler).imcType());
            }
            this.packedMobParams = normativeBannerMobParamsProviderMobParams;
            for (Map.Entry<MobExtraType, Map<String, String>> entry : this.tempMobParams.entrySet()) {
                switch (WhenMappings.$EnumSwitchMapping$0[entry.getKey().ordinal()]) {
                    case 1:
                        NormativeBannerMobParams normativeBannerMobParams = this.packedMobParams;
                        if (normativeBannerMobParams != null && (generalParams = normativeBannerMobParams.getGeneralParams()) != null) {
                            generalParams.putAll(entry.getValue());
                            break;
                        } else {
                            break;
                        }
                        break;
                    case 2:
                        NormativeBannerMobParams normativeBannerMobParams2 = this.packedMobParams;
                        if (normativeBannerMobParams2 != null && (showParams = normativeBannerMobParams2.getShowParams()) != null) {
                            showParams.putAll(entry.getValue());
                            break;
                        } else {
                            break;
                        }
                        break;
                    case 3:
                        NormativeBannerMobParams normativeBannerMobParams3 = this.packedMobParams;
                        if (normativeBannerMobParams3 != null && (clickParams = normativeBannerMobParams3.getClickParams()) != null) {
                            clickParams.putAll(entry.getValue());
                            break;
                        } else {
                            break;
                        }
                        break;
                    case 4:
                        NormativeBannerMobParams normativeBannerMobParams4 = this.packedMobParams;
                        if (normativeBannerMobParams4 != null && (clickDetailParams = normativeBannerMobParams4.getClickDetailParams()) != null) {
                            clickDetailParams.putAll(entry.getValue());
                            break;
                        } else {
                            break;
                        }
                        break;
                    case 5:
                        NormativeBannerMobParams normativeBannerMobParams5 = this.packedMobParams;
                        if (normativeBannerMobParams5 != null && (clickOthersParams = normativeBannerMobParams5.getClickOthersParams()) != null) {
                            clickOthersParams.putAll(entry.getValue());
                            break;
                        } else {
                            break;
                        }
                    case 6:
                        NormativeBannerMobParams normativeBannerMobParams6 = this.packedMobParams;
                        if (normativeBannerMobParams6 != null && (slideUpParams = normativeBannerMobParams6.getSlideUpParams()) != null) {
                            slideUpParams.putAll(entry.getValue());
                            break;
                        } else {
                            break;
                        }
                    case 7:
                        NormativeBannerMobParams normativeBannerMobParams7 = this.packedMobParams;
                        if (normativeBannerMobParams7 != null && (closeParams = normativeBannerMobParams7.getCloseParams()) != null) {
                            closeParams.putAll(entry.getValue());
                            break;
                        } else {
                            break;
                        }
                }
            }
            NormativeBannerMobParams normativeBannerMobParams8 = this.packedMobParams;
            if (normativeBannerMobParams8 == null) {
                return new NormativeBannerMobParams(true, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), getInnerPushRequestId());
            }
            return normativeBannerMobParams8;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.api.ban.bas67", "ass2mp", "java/lang/Exception", ProfileManager.VERSION);
            NormativeBannerMobParams normativeBannerMobParams9 = this.packedMobParams;
            if (normativeBannerMobParams9 == null) {
                return new NormativeBannerMobParams(true, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), getInnerPushRequestId());
            }
            return normativeBannerMobParams9;
        }
    }

    public final void addContentView() {
        InnerPushMessage lastShowMsg;
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative.addContentView.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BaseBannerViewNormative.this.addContentView();
                }
            });
            return;
        }
        NormativeBannerBuildParams normativeBannerBuildParams = new NormativeBannerBuildParams(null, "", "", null, 0.0d, new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0), new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0), new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0), new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0), false, "", new ChatIconRes(null, null, null, null, 15, null), "", new BannerColorRes(null, 0, 3, null), new BannerColorRes(null, 0, 3, null), "", new ChatIconRes(null, null, null, null, 15, null), null, "", "", false, null, new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0), false, false, Boolean.FALSE, new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0), new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0), new BannerColorRes(null, 0, 3, null), new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0), new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0), null, null, null, null, null, new int[]{0, 1, 2, 3}, new int[]{0, 1, 2});
        IInnerPushHandler iInnerPushHandler = this.innerPushHandler;
        if (iInnerPushHandler instanceof AbsBaseInnerPushHandler) {
            lastShowMsg = ((AbsBaseInnerPushHandler) iInnerPushHandler).getLastShowMsg();
        } else {
            lastShowMsg = null;
        }
        normativeBannerBuildParams.setPushMessage(lastShowMsg);
        normativeBannerBuildParams.setBannerStyle(this.mBannerStyle);
        normativeBannerBuildParams.setAvatarCustomView(this.mAvatarCustomView);
        normativeBannerBuildParams.setAvatarCustomML(this.mAvatarCustomML);
        normativeBannerBuildParams.setAvatarStyle(this.mAvatarStyle);
        normativeBannerBuildParams.setAvatarLeftImgRes(this.mAvatarLeftImgRes);
        normativeBannerBuildParams.setAvatarRightImgRes(this.mAvatarRightImgRes);
        normativeBannerBuildParams.setAvatarIconImgRes(this.mAvatarIconImgRes);
        normativeBannerBuildParams.setAvatarSmallIconImgRes(this.mAvatarSmallIconImgRes);
        normativeBannerBuildParams.setAvatarSmallIconPaintGreen(this.mAvatarSmallIconPaintGreen);
        normativeBannerBuildParams.setTitle(this.mTitle);
        normativeBannerBuildParams.setChatIcon(this.mChatIcon);
        normativeBannerBuildParams.setChatIcon2(this.mChatIcon2);
        normativeBannerBuildParams.setNameTag(this.mNameTag);
        normativeBannerBuildParams.setNameTagTextColor(this.mNameTagTextColor);
        normativeBannerBuildParams.setNameTagBgColor(this.mNameTagBgColor);
        normativeBannerBuildParams.setTitleSecond(this.mTitleSecond);
        normativeBannerBuildParams.setDescription(this.mDescription);
        normativeBannerBuildParams.setDescriptionFirst(this.mDescriptionFirst);
        normativeBannerBuildParams.setCheckDescriptionEmoji(this.mCheckDescriptionEmoji);
        normativeBannerBuildParams.setDescriptionIcon(this.mDescriptionIcon);
        normativeBannerBuildParams.setTailText(this.mTailText);
        normativeBannerBuildParams.setTailTextImg(this.mTailTextImg);
        normativeBannerBuildParams.setEmphasizedButton(this.mEmphasizedButton);
        normativeBannerBuildParams.setCheckTailTextEmoji(this.mCheckTailTextEmoji);
        normativeBannerBuildParams.setTailArrow(Boolean.valueOf(this.mTailArrow));
        normativeBannerBuildParams.setTailCoverImgRes(this.mTailCoverImgRes);
        normativeBannerBuildParams.setTailCircleLayerImgRes(this.mTailCircleLayerImgRes);
        normativeBannerBuildParams.setTailCircleLayerBgColorInt(this.mTailCircleLayerBgColorInt);
        normativeBannerBuildParams.setTailLeftImgRes(this.mTailLeftImgRes);
        normativeBannerBuildParams.setTailRightImgRes(this.mTailRightImgRes);
        normativeBannerBuildParams.setRootViewClickListener(getMRootViewClickListener());
        normativeBannerBuildParams.setCloseListener(assembleCloseListener());
        normativeBannerBuildParams.setAction1Listener(this.mAction1Listener);
        normativeBannerBuildParams.setAction2Listener(this.mAction2Listener);
        normativeBannerBuildParams.setMobParams(assembleMobParams());
        int[] iArr = this.mFirstLineOrder;
        assembleLineOrder(iArr);
        normativeBannerBuildParams.setFirstLineOrder(iArr);
        int[] iArr2 = this.mSecondLineOrder;
        assembleLineOrder(iArr2);
        normativeBannerBuildParams.setSecondLineOrder(iArr2);
        InnerPushServiceHandler innerPushServiceHandler = InnerPushServiceHandler.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        BaseNormativeBanner baseNormativeBannerBuildNormativeBanner = innerPushServiceHandler.buildNormativeBanner(context, this.mBannerStyle);
        if (baseNormativeBannerBuildNormativeBanner != null) {
            View viewBindLayout = baseNormativeBannerBuildNormativeBanner.bindLayout(normativeBannerBuildParams);
            if (viewBindLayout != null) {
                if (getChildCount() > 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
                }
                addView(viewBindLayout);
                this.hasContentAdded = true;
            }
            setBanner(baseNormativeBannerBuildNormativeBanner);
        }
    }

    public final void setTailArrowClickListener(Function3<? super View, ? super View, ? super View, Unit> function3) {
        this.mAction1Listener = function3;
    }

    public final void setTailCircleLayerImgClickListener(Function3<? super View, ? super View, ? super View, Unit> function3) {
        this.mAction1Listener = function3;
    }

    public final void setTailCoverImgClickListener(Function3<? super View, ? super View, ? super View, Unit> function3) {
        this.mAction1Listener = function3;
    }

    public final void setTailLeftImgClickListener(Function3<? super View, ? super View, ? super View, Unit> function3) {
        this.mAction1Listener = function3;
    }

    public final void setTailRightImgClickListener(Function0<Unit> function0) {
        this.mAction2Listener = function0;
    }

    public final void setTailTextClickListener(Function3<? super View, ? super View, ? super View, Unit> function3) {
        this.mAction1Listener = function3;
    }

    public final void setUiInfo(InnerPushUIInfo innerPushUIInfo) {
        this.uiInfo = innerPushUIInfo;
    }

    public final void setCloseListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mCloseListener = listener;
    }

    private final Integer getAvatarIconImgSize(int i) {
        InnerPushUIInfo innerPushUIInfo = this.uiInfo;
        if (innerPushUIInfo == null) {
            return Integer.valueOf(i);
        }
        return innerPushUIInfo.getAvatarIcon();
    }

    public final void setAvatarStyle(String style) {
        Intrinsics.checkNotNullParameter(style, "style");
        this.mAvatarStyle = style;
        checkAndRefreshContentView();
    }

    public final void setBannerStyle(String style) {
        Intrinsics.checkNotNullParameter(style, "style");
        if (this.uiInfo == null) {
            this.mBannerStyle = style;
        }
        checkAndRefreshContentView();
    }

    public final void setDescriptionIcon(String icon) {
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.mDescriptionIcon = icon;
        checkAndRefreshContentView();
    }

    private final int[] assembleLineOrder(int[] iArr) {
        int length = iArr.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (iArr[i2] < 0) {
                while (ArraysKt___ArraysKt.contains(iArr, i)) {
                    i++;
                }
                iArr[i2] = i;
            }
        }
        return iArr;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowDismiss(boolean z) {
        if (InnerPushOptExp.INSTANCE.optContentView()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        }
        if (z) {
            logInnerPushEvent("slide_up");
        }
    }

    public final void setAvatarRightImgRes(String str) {
        Integer avatar;
        InnerPushUIInfo innerPushUIInfo = this.uiInfo;
        if (innerPushUIInfo == null || (avatar = innerPushUIInfo.getAvatar()) == null || avatar.intValue() != 0) {
            this.mAvatarRightImgRes.setRes(str);
        }
        checkAndRefreshContentView();
    }

    public final void setAvatarSmallIconPaintGreen(boolean z) {
        Integer avatarIcon;
        InnerPushUIInfo innerPushUIInfo = this.uiInfo;
        if (innerPushUIInfo == null || ((avatarIcon = innerPushUIInfo.getAvatarIcon()) != null && avatarIcon.intValue() == 2)) {
            this.mAvatarSmallIconPaintGreen = z;
        }
        checkAndRefreshContentView();
    }

    public final void setTailArrow(boolean z) {
        Integer actionArea;
        InnerPushUIInfo innerPushUIInfo = this.uiInfo;
        if (innerPushUIInfo == null || ((actionArea = innerPushUIInfo.getActionArea()) != null && actionArea.intValue() == 1)) {
            this.mTailArrow = z;
            if (z) {
                this.mTailText = "";
            }
        }
        checkAndRefreshContentView();
    }

    public final void setTailCoverImgRes(UrlModel urlModel) {
        Integer actionArea;
        InnerPushUIInfo innerPushUIInfo = this.uiInfo;
        if (innerPushUIInfo == null || ((actionArea = innerPushUIInfo.getActionArea()) != null && actionArea.intValue() == 2)) {
            this.mTailCoverImgRes.setRes(urlModel);
            if (urlModel != null) {
                clearTailTextAndArrow();
            }
        }
        checkAndRefreshContentView();
    }

    public final void setTailLeftImgRes(UrlModel urlModel) {
        Integer actionArea;
        InnerPushUIInfo innerPushUIInfo = this.uiInfo;
        if (innerPushUIInfo == null || ((actionArea = innerPushUIInfo.getActionArea()) != null && actionArea.intValue() == 1)) {
            this.mTailLeftImgRes.setRes(urlModel);
            if (urlModel != null) {
                clearTailTextAndArrow();
            }
        }
        checkAndRefreshContentView();
    }

    public final void setTailRightImgRes(UrlModel urlModel) {
        Integer actionArea;
        InnerPushUIInfo innerPushUIInfo = this.uiInfo;
        if (innerPushUIInfo == null || ((actionArea = innerPushUIInfo.getActionArea()) != null && actionArea.intValue() == 1)) {
            this.mTailRightImgRes.setRes(urlModel);
        }
        checkAndRefreshContentView();
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    @Deprecated(message = "业务方无需继承")
    public void showBannerContent(BannerInfo content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (InnerPushOptExp.INSTANCE.optRepeatBind()) {
            this.hasContentAdded = false;
        }
        bindBannerContent(content);
        applyEmphasizedButton();
        addContentView();
    }

    public final void setAvatarRightImgRes(UrlModel urlModel) {
        Integer avatar;
        InnerPushUIInfo innerPushUIInfo = this.uiInfo;
        if (innerPushUIInfo == null || (avatar = innerPushUIInfo.getAvatar()) == null || avatar.intValue() != 0) {
            this.mAvatarRightImgRes.setRes(urlModel);
        }
        checkAndRefreshContentView();
    }

    public final void setTailCoverImgRes(int i) {
        Integer actionArea;
        InnerPushUIInfo innerPushUIInfo = this.uiInfo;
        if (innerPushUIInfo == null || ((actionArea = innerPushUIInfo.getActionArea()) != null && actionArea.intValue() == 2)) {
            this.mTailCoverImgRes.setRes(i);
            if (i != -1) {
                clearTailTextAndArrow();
            }
        }
        checkAndRefreshContentView();
    }

    public final void setTailLeftImgRes(int i) {
        Integer actionArea;
        InnerPushUIInfo innerPushUIInfo = this.uiInfo;
        if (innerPushUIInfo == null || ((actionArea = innerPushUIInfo.getActionArea()) != null && actionArea.intValue() == 1)) {
            this.mTailLeftImgRes.setRes(i);
            if (i != -1) {
                clearTailTextAndArrow();
            }
        }
        checkAndRefreshContentView();
    }

    public final void setTailRightImgRes(String str) {
        Integer actionArea;
        InnerPushUIInfo innerPushUIInfo = this.uiInfo;
        if (innerPushUIInfo == null || ((actionArea = innerPushUIInfo.getActionArea()) != null && actionArea.intValue() == 1)) {
            this.mTailRightImgRes.setRes(str);
        }
        checkAndRefreshContentView();
    }

    public final void setAvatarRightImgRes(int i) {
        Integer avatar;
        InnerPushUIInfo innerPushUIInfo = this.uiInfo;
        if (innerPushUIInfo == null || (avatar = innerPushUIInfo.getAvatar()) == null || avatar.intValue() != 0) {
            this.mAvatarRightImgRes.setRes(i);
        }
        checkAndRefreshContentView();
    }

    public final void setTailCoverImgRes(String str) {
        Integer actionArea;
        InnerPushUIInfo innerPushUIInfo = this.uiInfo;
        if (innerPushUIInfo == null || ((actionArea = innerPushUIInfo.getActionArea()) != null && actionArea.intValue() == 2)) {
            this.mTailCoverImgRes.setRes(str);
            if (!TextUtils.isEmpty(str)) {
                clearTailTextAndArrow();
            }
        }
        checkAndRefreshContentView();
    }

    public final void setTailLeftImgRes(String str) {
        Integer actionArea;
        InnerPushUIInfo innerPushUIInfo = this.uiInfo;
        if (innerPushUIInfo == null || ((actionArea = innerPushUIInfo.getActionArea()) != null && actionArea.intValue() == 1)) {
            this.mTailLeftImgRes.setRes(str);
            if (!TextUtils.isEmpty(str)) {
                clearTailTextAndArrow();
            }
        }
        checkAndRefreshContentView();
    }

    public final void setTailRightImgRes(int i) {
        Integer actionArea;
        InnerPushUIInfo innerPushUIInfo = this.uiInfo;
        if (innerPushUIInfo == null || ((actionArea = innerPushUIInfo.getActionArea()) != null && actionArea.intValue() == 1)) {
            this.mTailRightImgRes.setRes(i);
        }
        checkAndRefreshContentView();
    }

    public BaseBannerViewNormative(IInnerPushHandler innerPushHandler) {
        Integer templateStyle;
        InnerPushTemplateInfo templateInfo;
        Intrinsics.checkNotNullParameter(innerPushHandler, "innerPushHandler");
        this.innerPushHandler = innerPushHandler;
        String str = "high";
        this.mBannerStyle = "high";
        this.mAvatarStyle = "circle";
        InnerPushUIInfo widgetInfo = null;
        this.mAvatarLeftImgRes = new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0);
        this.mAvatarRightImgRes = new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0);
        this.mAvatarIconImgRes = new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0);
        this.mAvatarSmallIconImgRes = new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0);
        this.mTitle = "";
        this.mChatIcon = new ChatIconRes(null, null, null, null, 15, null);
        this.mChatIcon2 = new ChatIconRes(null, null, null, null, 15, null);
        this.mNameTag = "";
        this.mNameTagTextColor = new BannerColorRes(null, 0, 3, null);
        this.mNameTagBgColor = new BannerColorRes(null, 0, 3, null);
        this.mTitleSecond = "";
        this.mDescription = "";
        this.mDescriptionFirst = "";
        this.mDescriptionIcon = "";
        this.mTailText = "";
        this.mTailTextImg = new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0);
        this.mTailCoverImgRes = new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0);
        this.mTailCircleLayerImgRes = new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0);
        this.mTailCircleLayerBgColorInt = new BannerColorRes(null, 0, 3, null);
        this.mTailLeftImgRes = new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0);
        this.mTailRightImgRes = new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0);
        this.mFirstLineOrder = new int[]{-1, -1, -1, -1};
        this.mSecondLineOrder = new int[]{-1, -1, -1};
        this.tempMobParams = new LinkedHashMap();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative$special$$inlined$setDebounceClickListener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_ss_android_ugc_aweme_innerpush_api_banner_BaseBannerViewNormative$special$$inlined$setDebounceClickListener$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_ss_android_ugc_aweme_innerpush_api_banner_BaseBannerViewNormative$special$$inlined$setDebounceClickListener$1__onClick$___twin___(View view) {
                if (NoDoubleClickUtils.isDoubleClick(this)) {
                    return;
                }
                Function0<Unit> mRootViewClickListener = this.getMRootViewClickListener();
                if (mRootViewClickListener != null) {
                    mRootViewClickListener.invoke();
                }
                this.logInnerPushEvent("click_others");
            }

            public static void com_ss_android_ugc_aweme_innerpush_api_banner_BaseBannerViewNormative$special$$inlined$setDebounceClickListener$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(BaseBannerViewNormative$special$$inlined$setDebounceClickListener$1 baseBannerViewNormative$special$$inlined$setDebounceClickListener$1, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_ss_android_ugc_aweme_innerpush_api_banner_BaseBannerViewNormative$special$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(baseBannerViewNormative$special$$inlined$setDebounceClickListener$1, view);
                } else {
                    OperateMonitor.onClick(view, baseBannerViewNormative$special$$inlined$setDebounceClickListener$1.getClass().getName());
                    com_ss_android_ugc_aweme_innerpush_api_banner_BaseBannerViewNormative$special$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(baseBannerViewNormative$special$$inlined$setDebounceClickListener$1, view);
                }
            }

            public static void com_ss_android_ugc_aweme_innerpush_api_banner_BaseBannerViewNormative$special$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(BaseBannerViewNormative$special$$inlined$setDebounceClickListener$1 baseBannerViewNormative$special$$inlined$setDebounceClickListener$1, View view) {
                String simpleName;
                baseBannerViewNormative$special$$inlined$setDebounceClickListener$1.com_ss_android_ugc_aweme_innerpush_api_banner_BaseBannerViewNormative$special$$inlined$setDebounceClickListener$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(baseBannerViewNormative$special$$inlined$setDebounceClickListener$1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.api.ban.BaseBannerViewNormative$special$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_innerpush_api_banner_BaseBannerViewNormative$special$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        if (innerPushHandler instanceof AbsBaseInnerPushHandler) {
            InnerPushMessage lastShowMsg = ((AbsBaseInnerPushHandler) innerPushHandler).getLastShowMsg();
            if (lastShowMsg != null && (templateInfo = lastShowMsg.getTemplateInfo()) != null) {
                widgetInfo = templateInfo.getWidgetInfo();
            }
            this.uiInfo = widgetInfo;
            if (widgetInfo != null && (templateStyle = widgetInfo.getTemplateStyle()) != null && templateStyle.intValue() == 2) {
                str = "low";
            }
            this.mBannerStyle = str;
        }
    }

    public final void logInnerPushEvent(String str) {
        InnerPushTemplateInfo templateInfo;
        Long templateId;
        NormativeBannerMobParams normativeBannerMobParams = this.packedMobParams;
        if (normativeBannerMobParams != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (!normativeBannerMobParams.getGeneralParams().isEmpty()) {
                linkedHashMap.putAll(normativeBannerMobParams.getGeneralParams());
            }
            int iHashCode = str.hashCode();
            if (iHashCode != -1272607767) {
                if (iHashCode != 3529469) {
                    if (iHashCode == 592433658 && str.equals("click_others")) {
                        if (!normativeBannerMobParams.getClickParams().isEmpty()) {
                            linkedHashMap.putAll(normativeBannerMobParams.getClickParams());
                        }
                        if (!normativeBannerMobParams.getClickOthersParams().isEmpty()) {
                            linkedHashMap.putAll(normativeBannerMobParams.getClickOthersParams());
                        }
                        Map<String, String> map = this.tempMobParams.get(MobExtraType.CLICK);
                        if (map != null) {
                            for (Map.Entry<String, String> entry : map.entrySet()) {
                                linkedHashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        Map<String, String> map2 = this.tempMobParams.get(MobExtraType.CLICK_OTHERS);
                        if (map2 != null) {
                            for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                                linkedHashMap.put(entry2.getKey(), entry2.getValue());
                            }
                        }
                    }
                } else if (str.equals("show")) {
                    if (!normativeBannerMobParams.getShowParams().isEmpty()) {
                        linkedHashMap.putAll(normativeBannerMobParams.getShowParams());
                    }
                    Map<String, String> map3 = this.tempMobParams.get(MobExtraType.SHOW);
                    if (map3 != null) {
                        for (Map.Entry<String, String> entry3 : map3.entrySet()) {
                            linkedHashMap.put(entry3.getKey(), entry3.getValue());
                        }
                    }
                }
            } else if (str.equals("slide_up")) {
                if (!normativeBannerMobParams.getSlideUpParams().isEmpty()) {
                    linkedHashMap.putAll(normativeBannerMobParams.getSlideUpParams());
                }
                Map<String, String> map4 = this.tempMobParams.get(MobExtraType.SLIDE_UP);
                if (map4 != null) {
                    for (Map.Entry<String, String> entry4 : map4.entrySet()) {
                        linkedHashMap.put(entry4.getKey(), entry4.getValue());
                    }
                }
            }
            InnerPushMessage innerPushMessage = normativeBannerMobParams.getInnerPushMessage();
            if (innerPushMessage != null && (templateInfo = innerPushMessage.getTemplateInfo()) != null) {
                if (!normativeBannerMobParams.getUseNewMobRule()) {
                    return;
                }
                String str2 = "";
                if (!TextUtils.isEmpty(templateInfo.getGroupTag())) {
                    String groupTag = templateInfo.getGroupTag();
                    if (groupTag == null) {
                        groupTag = "";
                    }
                    linkedHashMap.put("group_tag", groupTag);
                }
                if (!TextUtils.isEmpty(templateInfo.getTypeTag())) {
                    String typeTag = templateInfo.getTypeTag();
                    if (typeTag != null) {
                        str2 = typeTag;
                    }
                    linkedHashMap.put("type_tag", str2);
                }
                InnerPushMessage innerPushMessage2 = normativeBannerMobParams.getInnerPushMessage();
                Long templateId2 = null;
                if (innerPushMessage2 != null && innerPushMessage2.getTemplateId() != null) {
                    InnerPushMessage innerPushMessage3 = normativeBannerMobParams.getInnerPushMessage();
                    if (innerPushMessage3 != null) {
                        templateId = innerPushMessage3.getTemplateId();
                    } else {
                        templateId = null;
                    }
                    Intrinsics.checkNotNull(templateId);
                    if (templateId.longValue() > 0) {
                        InnerPushMessage innerPushMessage4 = normativeBannerMobParams.getInnerPushMessage();
                        if (innerPushMessage4 != null) {
                            templateId2 = innerPushMessage4.getTemplateId();
                        }
                        linkedHashMap.put("template_id", String.valueOf(templateId2));
                    }
                }
            }
            BannerWindowConfig config = getConfig();
            if (config != null) {
                linkedHashMap.put("show_duration", String.valueOf(config.getShowDuration()));
            }
            linkedHashMap.remove("action_type");
            InnerPushServiceHandler innerPushServiceHandler = InnerPushServiceHandler.INSTANCE;
            if (Intrinsics.areEqual(str, "click_others") && !normativeBannerMobParams.getUseNewMobRule()) {
                str = "click";
            }
            innerPushServiceHandler.logInnerPushEvent(new InnerPushMobParams(str, linkedHashMap, getInnerPushRequestId()), normativeBannerMobParams.getInnerPushMessage());
        }
    }

    private final void updateFirstLinePosi(int i, int i2) {
        int[] iArr = this.mFirstLineOrder;
        int length = iArr.length - 1;
        if (i >= 0 && i <= length && i2 >= 0 && i2 <= length) {
            iArr[i2] = i;
        }
    }

    private final void updateSecondLinePosi(int i, int i2) {
        int[] iArr = this.mSecondLineOrder;
        int length = iArr.length - 1;
        if (i >= 0 && i <= length && i2 >= 0 && i2 <= length) {
            iArr[i2] = i;
        }
    }

    public final void setAvatarCustomView(View avatarView, double d) {
        Intrinsics.checkNotNullParameter(avatarView, "avatarView");
        this.mAvatarCustomView = avatarView;
        this.mAvatarCustomML = d;
        checkAndRefreshContentView();
    }

    public static boolean com_ss_android_ugc_aweme_innerpush_api_banner_BaseBannerViewNormative_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(BaseBannerViewNormative baseBannerViewNormative, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(baseBannerViewNormative.com_ss_android_ugc_aweme_innerpush_api_banner_BaseBannerViewNormative__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, baseBannerViewNormative);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.api.ban.bas67", "com_ss_android_ugc_aweme_innerpush_api_banner_BaseBannerViewNormative_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void appendInnerPushMobParams(MobExtraType actionType, Map<String, String> params) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(params, "params");
        try {
            Map<String, String> linkedHashMap = this.tempMobParams.get(actionType);
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            linkedHashMap.putAll(params);
            this.tempMobParams.put(actionType, linkedHashMap);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.api.ban.bas67", "apinnpusmp", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void setAvatarIconImgRes(int i, int i2) {
        Integer avatarIconImgSize = getAvatarIconImgSize(i2);
        if (avatarIconImgSize != null) {
            if (avatarIconImgSize.intValue() == 1) {
                this.mAvatarIconImgRes.setRes(i);
            } else if (avatarIconImgSize.intValue() == 2) {
                this.mAvatarSmallIconImgRes.setRes(i);
            }
        }
        checkAndRefreshContentView();
    }

    public final void setAvatarLeftImgRes(UrlModel urlModel, String callerId) {
        Integer avatar;
        Intrinsics.checkNotNullParameter(callerId, "callerId");
        InnerPushUIInfo innerPushUIInfo = this.uiInfo;
        if (innerPushUIInfo == null || (avatar = innerPushUIInfo.getAvatar()) == null || avatar.intValue() != 0) {
            this.mAvatarLeftImgRes.setRes(urlModel);
            this.mAvatarLeftImgRes.setCallerId(callerId);
        }
        checkAndRefreshContentView();
    }

    public final void setDescriptionFirst(CharSequence descriptionFirst, int i) {
        Integer descSecondary;
        Intrinsics.checkNotNullParameter(descriptionFirst, "descriptionFirst");
        InnerPushUIInfo innerPushUIInfo = this.uiInfo;
        if (innerPushUIInfo == null || ((descSecondary = innerPushUIInfo.getDescSecondary()) != null && descSecondary.intValue() == 1)) {
            this.mDescriptionFirst = descriptionFirst;
            if (i > -1) {
                updateSecondLinePosi(1, i);
            }
        }
        checkAndRefreshContentView();
    }

    public final void setTitleMain(String title, int i) {
        Integer titlePrimary;
        Intrinsics.checkNotNullParameter(title, "title");
        InnerPushUIInfo innerPushUIInfo = this.uiInfo;
        if (innerPushUIInfo == null || ((titlePrimary = innerPushUIInfo.getTitlePrimary()) != null && titlePrimary.intValue() == 1)) {
            this.mTitle = title;
            if (i > -1) {
                updateFirstLinePosi(0, i);
            }
        }
        checkAndRefreshContentView();
    }

    public final void setTitleNameTag(String tag, int i) {
        Integer titleTag;
        Intrinsics.checkNotNullParameter(tag, "tag");
        InnerPushUIInfo innerPushUIInfo = this.uiInfo;
        if (innerPushUIInfo == null || ((titleTag = innerPushUIInfo.getTitleTag()) != null && titleTag.intValue() == 1)) {
            this.mNameTag = tag;
            if (i > -1) {
                updateFirstLinePosi(2, i);
            }
        }
        checkAndRefreshContentView();
    }

    public final void setTitleSecond(String secondTitle, int i) {
        Integer titleSecondary;
        Intrinsics.checkNotNullParameter(secondTitle, "secondTitle");
        InnerPushUIInfo innerPushUIInfo = this.uiInfo;
        if (innerPushUIInfo == null || ((titleSecondary = innerPushUIInfo.getTitleSecondary()) != null && titleSecondary.intValue() == 1)) {
            this.mTitleSecond = secondTitle;
            if (i > -1) {
                updateFirstLinePosi(3, i);
            }
        }
        checkAndRefreshContentView();
    }

    public final void setAvatarIconImgRes(UrlModel urlModel, int i) {
        Integer avatarIconImgSize = getAvatarIconImgSize(i);
        if (avatarIconImgSize != null) {
            if (avatarIconImgSize.intValue() == 1) {
                this.mAvatarIconImgRes.setRes(urlModel);
            } else if (avatarIconImgSize.intValue() == 2) {
                this.mAvatarSmallIconImgRes.setRes(urlModel);
            }
        }
        checkAndRefreshContentView();
    }

    public final void setAvatarIconImgRes(String str, int i) {
        Integer avatarIconImgSize = getAvatarIconImgSize(i);
        if (avatarIconImgSize != null) {
            if (avatarIconImgSize.intValue() == 1) {
                this.mAvatarIconImgRes.setRes(str);
            } else if (avatarIconImgSize.intValue() == 2) {
                this.mAvatarSmallIconImgRes.setRes(str);
            }
        }
        checkAndRefreshContentView();
    }

    public final void setTailText(CharSequence text, boolean z, boolean z2) {
        Integer actionArea;
        Intrinsics.checkNotNullParameter(text, "text");
        InnerPushUIInfo innerPushUIInfo = this.uiInfo;
        if (innerPushUIInfo == null || ((actionArea = innerPushUIInfo.getActionArea()) != null && actionArea.intValue() == 1)) {
            this.mTailText = text;
            this.mCheckTailTextEmoji = z;
            this.mEmphasizedButtonExternal = z2;
        }
        checkAndRefreshContentView();
    }

    public final void setDescriptionChatIcon(CharSequence mainText, String str, int i) {
        Integer descIcon;
        Intrinsics.checkNotNullParameter(mainText, "mainText");
        InnerPushUIInfo innerPushUIInfo = this.uiInfo;
        if (innerPushUIInfo == null || ((descIcon = innerPushUIInfo.getDescIcon()) != null && descIcon.intValue() == 1)) {
            this.mChatIcon2.setMainText(mainText);
            this.mChatIcon2.setUrl(str);
            if (i > -1) {
                updateSecondLinePosi(0, i);
            }
        }
        checkAndRefreshContentView();
    }

    public final void setDescriptionMain(CharSequence charSequence, boolean z, int i) {
        Integer descPrimary;
        InnerPushUIInfo innerPushUIInfo = this.uiInfo;
        if (innerPushUIInfo == null || ((descPrimary = innerPushUIInfo.getDescPrimary()) != null && descPrimary.intValue() == 1)) {
            if (charSequence != null) {
                this.mDescription = charSequence;
            }
            this.mCheckDescriptionEmoji = z;
            if (i > -1) {
                updateSecondLinePosi(2, i);
            }
        }
        checkAndRefreshContentView();
    }

    public final void setTailCircleLayerImgRes(int i, int i2, String bgColorString) {
        Integer actionArea;
        Intrinsics.checkNotNullParameter(bgColorString, "bgColorString");
        InnerPushUIInfo innerPushUIInfo = this.uiInfo;
        if (innerPushUIInfo == null || ((actionArea = innerPushUIInfo.getActionArea()) != null && actionArea.intValue() == 1)) {
            this.mTailCircleLayerImgRes.setRes(i);
            this.mTailCircleLayerBgColorInt.setRes(i2);
            this.mTailCircleLayerBgColorInt.setRes(bgColorString);
            if (i != -1) {
                clearTailTextAndArrow();
            }
        }
        checkAndRefreshContentView();
    }

    public final void setTailText(CharSequence text, int i, int i2) {
        Integer actionArea;
        Intrinsics.checkNotNullParameter(text, "text");
        InnerPushUIInfo innerPushUIInfo = this.uiInfo;
        if (innerPushUIInfo == null || ((actionArea = innerPushUIInfo.getActionArea()) != null && actionArea.intValue() == 1)) {
            this.mTailText = text;
            this.mTailTextImg.setResID(i);
            this.mTailTextImg.setPosi(i2);
        }
        checkAndRefreshContentView();
    }

    public final void setAvatarLeftImgRes(String str, AvatarResType type, String callerId) {
        Integer avatar;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(callerId, "callerId");
        InnerPushUIInfo innerPushUIInfo = this.uiInfo;
        if (innerPushUIInfo == null || (avatar = innerPushUIInfo.getAvatar()) == null || avatar.intValue() != 0) {
            this.mAvatarLeftImgRes.setRes(str);
            this.mAvatarLeftImgRes.setType(type);
            this.mAvatarLeftImgRes.setCallerId(callerId);
        }
        checkAndRefreshContentView();
    }

    public final void setTailCircleLayerImgRes(UrlModel urlModel, int i, String bgColorString) {
        Integer actionArea;
        Intrinsics.checkNotNullParameter(bgColorString, "bgColorString");
        InnerPushUIInfo innerPushUIInfo = this.uiInfo;
        if (innerPushUIInfo == null || ((actionArea = innerPushUIInfo.getActionArea()) != null && actionArea.intValue() == 1)) {
            this.mTailCircleLayerImgRes.setRes(urlModel);
            this.mTailCircleLayerBgColorInt.setRes(i);
            this.mTailCircleLayerBgColorInt.setRes(bgColorString);
            if (urlModel != null) {
                clearTailTextAndArrow();
            }
        }
        checkAndRefreshContentView();
    }

    public final void setTailText(CharSequence text, UrlModel urlModel, int i) {
        Integer actionArea;
        Intrinsics.checkNotNullParameter(text, "text");
        InnerPushUIInfo innerPushUIInfo = this.uiInfo;
        if (innerPushUIInfo == null || ((actionArea = innerPushUIInfo.getActionArea()) != null && actionArea.intValue() == 1)) {
            this.mTailText = text;
            this.mTailTextImg.setUrlModel(urlModel);
            this.mTailTextImg.setPosi(i);
        }
        checkAndRefreshContentView();
    }

    public final void setAvatarLeftImgRes(int i, AvatarResType type, String callerId) {
        Integer avatar;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(callerId, "callerId");
        InnerPushUIInfo innerPushUIInfo = this.uiInfo;
        if (innerPushUIInfo == null || (avatar = innerPushUIInfo.getAvatar()) == null || avatar.intValue() != 0) {
            this.mAvatarLeftImgRes.setRes(i);
            this.mAvatarLeftImgRes.setType(type);
            this.mAvatarLeftImgRes.setCallerId(callerId);
        }
        checkAndRefreshContentView();
    }

    public final void setTailCircleLayerImgRes(String str, int i, String bgColorString) {
        Integer actionArea;
        Intrinsics.checkNotNullParameter(bgColorString, "bgColorString");
        InnerPushUIInfo innerPushUIInfo = this.uiInfo;
        if (innerPushUIInfo == null || ((actionArea = innerPushUIInfo.getActionArea()) != null && actionArea.intValue() == 1)) {
            this.mTailCircleLayerImgRes.setRes(str);
            this.mTailCircleLayerBgColorInt.setRes(i);
            this.mTailCircleLayerBgColorInt.setRes(bgColorString);
            if (!TextUtils.isEmpty(str)) {
                clearTailTextAndArrow();
            }
        }
        checkAndRefreshContentView();
    }

    public final void setTitleNameTagWithColor(String tag, int i, int i2, int i3) {
        Integer titleTag;
        Intrinsics.checkNotNullParameter(tag, "tag");
        InnerPushUIInfo innerPushUIInfo = this.uiInfo;
        if (innerPushUIInfo == null || ((titleTag = innerPushUIInfo.getTitleTag()) != null && titleTag.intValue() == 1)) {
            this.mNameTag = tag;
            this.mNameTagTextColor.setRes(i2);
            this.mNameTagBgColor.setRes(i3);
            if (i > -1) {
                updateFirstLinePosi(2, i);
            }
        }
        checkAndRefreshContentView();
    }

    public final void setTitleNameTagWithColor(String tag, int i, String textColor, String bgColor) {
        Integer titleTag;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(textColor, "textColor");
        Intrinsics.checkNotNullParameter(bgColor, "bgColor");
        InnerPushUIInfo innerPushUIInfo = this.uiInfo;
        if (innerPushUIInfo == null || ((titleTag = innerPushUIInfo.getTitleTag()) != null && titleTag.intValue() == 1)) {
            this.mNameTag = tag;
            this.mNameTagTextColor.setRes(textColor);
            this.mNameTagBgColor.setRes(bgColor);
            if (i > -1) {
                updateFirstLinePosi(2, i);
            }
        }
        checkAndRefreshContentView();
    }

    public final void setTailText(CharSequence text, String str, int i, boolean z) {
        Integer actionArea;
        Intrinsics.checkNotNullParameter(text, "text");
        InnerPushUIInfo innerPushUIInfo = this.uiInfo;
        if (innerPushUIInfo == null || ((actionArea = innerPushUIInfo.getActionArea()) != null && actionArea.intValue() == 1)) {
            this.mTailText = text;
            this.mTailTextImg.setUrl(str);
            this.mTailTextImg.setPosi(i);
            this.mEmphasizedButtonExternal = z;
        }
        checkAndRefreshContentView();
    }

    public static /* synthetic */ void setAvatarIconImgRes$default(BaseBannerViewNormative baseBannerViewNormative, int i, int i2, int i3, Object obj) {
        if (obj == null) {
            if ((i3 & 2) != 0) {
                i2 = 1;
            }
            baseBannerViewNormative.setAvatarIconImgRes(i, i2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setAvatarIconImgRes");
    }

    public static /* synthetic */ void setAvatarLeftImgRes$default(BaseBannerViewNormative baseBannerViewNormative, UrlModel urlModel, String str, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                str = "";
            }
            baseBannerViewNormative.setAvatarLeftImgRes(urlModel, str);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setAvatarLeftImgRes");
    }

    public static /* synthetic */ void setDescriptionFirst$default(BaseBannerViewNormative baseBannerViewNormative, CharSequence charSequence, int i, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                i = -1;
            }
            baseBannerViewNormative.setDescriptionFirst(charSequence, i);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setDescriptionFirst");
    }

    public static /* synthetic */ void setTitleMain$default(BaseBannerViewNormative baseBannerViewNormative, String str, int i, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                i = -1;
            }
            baseBannerViewNormative.setTitleMain(str, i);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setTitleMain");
    }

    public static /* synthetic */ void setTitleNameTag$default(BaseBannerViewNormative baseBannerViewNormative, String str, int i, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                i = -1;
            }
            baseBannerViewNormative.setTitleNameTag(str, i);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setTitleNameTag");
    }

    public static /* synthetic */ void setTitleSecond$default(BaseBannerViewNormative baseBannerViewNormative, String str, int i, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                i = -1;
            }
            baseBannerViewNormative.setTitleSecond(str, i);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setTitleSecond");
    }

    public static /* synthetic */ void setAvatarIconImgRes$default(BaseBannerViewNormative baseBannerViewNormative, String str, int i, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                i = 1;
            }
            baseBannerViewNormative.setAvatarIconImgRes(str, i);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setAvatarIconImgRes");
    }

    public final void setTitleChatIcon(CharSequence mainText, String str, int i, Integer num, Integer num2) {
        Integer titleIcon;
        Intrinsics.checkNotNullParameter(mainText, "mainText");
        InnerPushUIInfo innerPushUIInfo = this.uiInfo;
        if (innerPushUIInfo == null || ((titleIcon = innerPushUIInfo.getTitleIcon()) != null && titleIcon.intValue() == 1)) {
            this.mChatIcon.setMainText(mainText);
            this.mChatIcon.setUrl(str);
            this.mChatIcon.setBgDrawableId(num);
            this.mChatIcon.setTextSize(num2);
            if (i > -1) {
                updateFirstLinePosi(1, i);
            }
        }
        checkAndRefreshContentView();
    }

    public static /* synthetic */ void setDescriptionMain$default(BaseBannerViewNormative baseBannerViewNormative, CharSequence charSequence, boolean z, int i, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                z = false;
            }
            if ((i2 & 4) != 0) {
                i = -1;
            }
            baseBannerViewNormative.setDescriptionMain(charSequence, z, i);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setDescriptionMain");
    }

    public static /* synthetic */ void setTailCircleLayerImgRes$default(BaseBannerViewNormative baseBannerViewNormative, String str, int i, String str2, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                i = -1;
            }
            if ((i2 & 4) != 0) {
                str2 = "";
            }
            baseBannerViewNormative.setTailCircleLayerImgRes(str, i, str2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setTailCircleLayerImgRes");
    }

    public static /* synthetic */ void setAvatarLeftImgRes$default(BaseBannerViewNormative baseBannerViewNormative, String str, AvatarResType avatarResType, String str2, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                avatarResType = AvatarResType.STATIC;
            }
            if ((i & 4) != 0) {
                str2 = "";
            }
            baseBannerViewNormative.setAvatarLeftImgRes(str, avatarResType, str2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setAvatarLeftImgRes");
    }

    public static /* synthetic */ void setTailText$default(BaseBannerViewNormative baseBannerViewNormative, CharSequence charSequence, boolean z, boolean z2, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                z = false;
            }
            if ((i & 4) != 0) {
                z2 = false;
            }
            baseBannerViewNormative.setTailText(charSequence, z, z2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setTailText");
    }

    public static /* synthetic */ void setAvatarLeftImgRes$default(BaseBannerViewNormative baseBannerViewNormative, int i, AvatarResType avatarResType, String str, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                avatarResType = AvatarResType.STATIC;
            }
            if ((i2 & 4) != 0) {
                str = "";
            }
            baseBannerViewNormative.setAvatarLeftImgRes(i, avatarResType, str);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setAvatarLeftImgRes");
    }

    public static /* synthetic */ void setTailText$default(BaseBannerViewNormative baseBannerViewNormative, CharSequence charSequence, String str, int i, boolean z, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 8) != 0) {
                z = false;
            }
            baseBannerViewNormative.setTailText(charSequence, str, i, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setTailText");
    }

    public static /* synthetic */ void setTitleChatIcon$default(BaseBannerViewNormative baseBannerViewNormative, CharSequence charSequence, String str, int i, Integer num, Integer num2, int i2, Object obj) {
        Integer num3 = num;
        int i3 = i;
        String str2 = str;
        if (obj == null) {
            Integer num4 = null;
            if ((i2 & 2) != 0) {
                str2 = null;
            }
            if ((i2 & 4) != 0) {
                i3 = -1;
            }
            if ((i2 & 8) != 0) {
                num3 = null;
            }
            if ((i2 & 16) == 0) {
                num4 = num2;
            }
            baseBannerViewNormative.setTitleChatIcon(charSequence, str2, i3, num3, num4);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setTitleChatIcon");
    }
}
