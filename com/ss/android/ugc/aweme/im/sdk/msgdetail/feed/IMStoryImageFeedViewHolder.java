package com.ss.android.ugc.aweme.im.sdk.msgdetail.feed;

import X.C00F1;
import X.C01G4;
import X.C0MGX;
import X.C12KL;
import X.C1728450uyG;
import X.C1731680v3T;
import X.C1733910v74;
import X.C1733920v75;
import X.C1746130vQm;
import X.C1746150vQo;
import X.C1746160vQp;
import X.C1746290vR2;
import X.C1752010vaG;
import X.C1754270vdu;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C1900090zR6;
import X.C2293841Ejj;
import X.C515560K3r;
import X.C530200Kk3;
import X.C555440Ljf;
import X.C574620MYv;
import X.C782830UgY;
import X.InterfaceC1746300vR3;
import X.InterfaceC1877440yqZ;
import X.InterfaceC575390Mak;
import Y.ACListenerS46S0200000_34;
import Y.ACallableS421S0100000_34;
import Y.AContinuationS679S0100000_34;
import Y.ARunnableS370S0100000_34;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.common.utils.UExKt;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.Postprocessor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.abtest.IMHamletImageShareSetting;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.story.WaitCollShootView;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.detail.historymedia.HistoryMediaActivity;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryImageFeedViewHolder;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.util.DownloadPicOrVideoUtil;
import com.ss.android.ugc.aweme.im.sdk.service.ImAwemeDetailService;
import com.ss.android.ugc.aweme.im.sdk.widget.photodraweeview.PhotoDraweeView;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import defpackage.v2;
import java.io.File;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS236S0300000_13;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes29.dex */
public class IMStoryImageFeedViewHolder extends AbsIMStoryTypeViewHolder {
    public View A;
    public DuxImageView B;
    public final boolean r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10782t;
    public UrlModel u;
    public final boolean v;
    public final C1746150vQo w;
    public final C1728450uyG x;
    public ViewStub y;
    public ConstraintLayout z;

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public boolean LIZIZ() {
        return !(this instanceof IMChangeStoryImageAnimFeedViewHolder);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public int LJI() {
        return R.layout.__res_0x7f0d17e0;
    }

    public Postprocessor LJIL(SimpleDraweeView pictureIv) {
        Intrinsics.checkNotNullParameter(pictureIv, "pictureIv");
        return null;
    }

    public boolean LJJIIJ() {
        return false;
    }

    public boolean LJIJJ() {
        return this.r;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final SimpleDraweeView LJFF() {
        return LJIJJLI();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void LJIIIZ() {
        LJIJ(true);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void LJIILLIIL() {
        new DownloadPicOrVideoUtil().LIZIZ(this.d, this.u, this.c);
    }

    public final SimpleDraweeView LJIJJLI() {
        Object value = this.s.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SimpleDraweeView) value;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public void onDestroy() {
        super.onDestroy();
        C530200Kk3 c530200Kk3LIZIZ = ((ImAwemeDetailService) IMProxy.get().getAwemeDetailService()).LIZIZ();
        if (c530200Kk3LIZIZ != null) {
            c530200Kk3LIZIZ.LIZ.clear();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public void LJIIIIZZ() {
        PhotoDraweeView photoDraweeView;
        super.LJIIIIZZ();
        SimpleDraweeView simpleDraweeViewLJIJJLI = LJIJJLI();
        if (simpleDraweeViewLJIJJLI instanceof PhotoDraweeView) {
            photoDraweeView = (PhotoDraweeView) simpleDraweeViewLJIJJLI;
        } else {
            photoDraweeView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(LJIJJLI(), new View.OnLongClickListener() { // from class: X.0523
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, AnonymousClass0523.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(AnonymousClass0523 anonymousClass0523, View view) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(anonymousClass0523.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.msg3.f.IMStoryImageFeedViewHolder$initView$1", "com_ss_android_ugc_aweme_im_sdk_msgdetail_feed_IMStoryImageFeedViewHolder$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                anonymousClass0523.a.LJIJ(true);
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        if (photoDraweeView != null) {
            photoDraweeView.setHorizontalScroll(false);
            photoDraweeView.setOnDoubleTapListener(new GestureDetector.OnDoubleTapListener() { // from class: X.0vQk
                @Override // android.view.GestureDetector.OnDoubleTapListener
                public final boolean onDoubleTapEvent(MotionEvent e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    return false;
                }

                @Override // android.view.GestureDetector.OnDoubleTapListener
                public final boolean onDoubleTap(MotionEvent e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    this.a.LJ(e.getX(), e.getY());
                    return true;
                }

                @Override // android.view.GestureDetector.OnDoubleTapListener
                public final boolean onSingleTapConfirmed(MotionEvent e) {
                    C1351240l9r c1351240l9r;
                    Intrinsics.checkNotNullParameter(e, "e");
                    IMStoryImageFeedViewHolder iMStoryImageFeedViewHolder = this.a;
                    if (iMStoryImageFeedViewHolder.v && iMStoryImageFeedViewHolder.a.LJ.getActivity() != null) {
                        Fragment fragment = iMStoryImageFeedViewHolder.a.LJ;
                        if ((fragment instanceof C1351240l9r) && (c1351240l9r = (C1351240l9r) fragment) != null) {
                            c1351240l9r.back(true);
                        }
                    }
                    return this.a.LJJIIJ();
                }
            });
        }
        if (this.v) {
            int i = C00F1.LIZ;
            int i2 = C00F1.LIZ;
            if (photoDraweeView != null) {
                photoDraweeView.setMaximumScale(i2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean LJIIZILJ() {
        /*
            r5 = this;
            com.bytedance.im.core.model.Message r0 = r5.c
            r3 = 0
            if (r0 != 0) goto L6
            return r3
        L6:
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r1 = r5.e
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent
            r4 = 0
            if (r0 == 0) goto L61
            com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent r1 = (com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent) r1
            if (r1 == 0) goto L61
            boolean r0 = r1.isSendRaw()
            if (r0 == 0) goto L60
            boolean r0 = r1.isGif()
            if (r0 != 0) goto L60
            int r0 = r1.getWidth()
            float r2 = (float) r0
            int r0 = r1.getHeight()
            float r1 = (float) r0
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ImLongCoverRatioExperiment.LIZ(r2, r1)
            if (r0 != 0) goto L60
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ImLongCoverRatioExperiment.LIZIZ(r2, r1)
            if (r0 != 0) goto L60
            com.bytedance.im.core.model.Message r0 = r5.c
            java.lang.String r0 = X.C1752010vaG.LIZJ(r0)
            if (r0 == 0) goto L5f
            int r0 = r0.length()
            if (r0 == 0) goto L5f
            com.bytedance.im.core.model.Message r0 = r5.c
            java.lang.String r2 = X.C1752010vaG.LIZIZ(r0)
            com.bytedance.im.core.model.Message r1 = r5.c
            if (r1 == 0) goto L55
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            r0 = 6
            boolean r0 = X.C0MGX.LJI(r1, r4, r3, r0)
            if (r0 != 0) goto L5b
        L55:
            boolean r0 = com.ss.android.ugc.aweme.utils.FileUtils.LIZ(r2)
            if (r0 == 0) goto L5c
        L5b:
            r3 = 1
        L5c:
            r0 = r3 ^ 1
            return r0
        L5f:
            return r3
        L60:
            return r3
        L61:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryImageFeedViewHolder.LJIIZILJ():boolean");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public void LJIILJJIL() {
        String str;
        String str2;
        StoryPictureContent.MicroGameData microGameData;
        String realIconUrl;
        C1754270vdu.LIZIZ().LJJIL();
        C1731680v3T.LIZ.LJIILJJIL(this.c);
        Activity previousActivity = ActivityStack.getPreviousActivity();
        if (previousActivity != null && (previousActivity instanceof HistoryMediaActivity)) {
            str = "chat_detail";
        } else {
            str = this.a.LJIIIIZZ;
        }
        if (Intrinsics.areEqual(this.a.LJI.LJ().getEnterFrom(), "chat_cell_show")) {
            str = "chat_cell_show";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        Message message = this.c;
        if (message != null && message.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
            str2 = "group";
        } else {
            str2 = "private";
        }
        eventMapBuilderNewBuilder.appendParam("chat_type", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("picture_view", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryImageFeedViewHolder", "com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryImageFeedViewHolder", "onViewHolderSelected", "()V", "0");
        if (IMHamletImageShareSetting.LIZ()) {
            BaseContent baseContent = this.e;
            if ((baseContent instanceof StoryPictureContent) && (microGameData = ((StoryPictureContent) baseContent).getMicroGameData()) != null && microGameData.validAnchorType().booleanValue() && Intrinsics.areEqual(microGameData.getAnchorType(), "2") && (realIconUrl = microGameData.getRealIconUrl()) != null && IMExtensionsKt.isNonNullOrEmpty(realIconUrl)) {
                new C1746160vQp(microGameData, "_view").report();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0Kae] */
    public void LJJII() {
        final Message message = this.c;
        if (message != null) {
            if (!C574620MYv.LIZJ(message, false)) {
                int msgType = message.getMsgType();
                String str = C1848800y6N.LIZ;
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJIL(msgType, PushMessageHelper.MESSAGE_TYPE);
                C1866710yZG.LJFF("im_duoshan_unavailable_video_display", c1849320y7D.builder());
            }
            if (message.getMsgType() != 91) {
                final UrlModel urlModel = this.u;
                final ?? r3 = new InterfaceC1746300vR3() { // from class: X.0Kae
                    @Override // X.InterfaceC1746300vR3
                    public final void onFailed() {
                        C559630LqQ.LJFF("image save failed", false, false, true, 4);
                    }

                    @Override // X.InterfaceC1746300vR3
                    public final void LIZ(final String str2) {
                        if (str2 == null) {
                            C559630LqQ.LJFF("imagePath null", false, false, true, 4);
                            return;
                        }
                        IMStoryImageFeedViewHolder iMStoryImageFeedViewHolder = this.LIZ;
                        final long index = message.getIndex();
                        iMStoryImageFeedViewHolder.getClass();
                        Hive.INSTANCE.loadService(IExternalService.class).addOnSuccess(new ServiceLoadSuccessCallback() { // from class: X.0JiH
                            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback
                            public final void onSuccess(Object obj, String str3) {
                                final IExternalService iExternalService = (IExternalService) obj;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("scan path ");
                                sb.append(str2);
                                IMLog.i(StringBuilderCache.release(sb));
                                final String str4 = str2;
                                final long j = index;
                                ImTask.callInBackground("IMStoryImageFeedViewHolder_scanQrCode", new Callable() { // from class: X.0Kk2
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        IMLog.i("start scan");
                                        String text = iExternalService.qrCodeService().scanPicture(str4);
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("qrResult=");
                                        sb2.append(text);
                                        IMLog.i(StringBuilderCache.release(sb2));
                                        if (!FileHelper.LJIJJ(str4)) {
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("remove file failed. path: ");
                                            sb3.append(str4);
                                            C559630LqQ.LJI(new IllegalStateException(StringBuilderCache.release(sb3)), false, false, 14);
                                        }
                                        if (text != null && text.length() != 0) {
                                            C530200Kk3 c530200Kk3LIZIZ = ((ImAwemeDetailService) IMProxy.get().getAwemeDetailService()).LIZIZ();
                                            if (c530200Kk3LIZIZ != null) {
                                                String index2 = String.valueOf(j);
                                                Intrinsics.checkNotNullParameter(index2, "index");
                                                Intrinsics.checkNotNullParameter(text, "text");
                                                c530200Kk3LIZIZ.LIZ.put(index2, text);
                                            }
                                            EventBusWrapper.post(new C405640Fod(j));
                                        }
                                        return Unit.INSTANCE;
                                    }
                                });
                            }
                        }).addOnFail((PluginLoadFailCallback) new PluginLoadFailCallback() { // from class: X.0JgW
                            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
                            public final void onFail(String str3, int i) {
                            }

                            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback
                            public final /* synthetic */ void onInternalFail(String str3, Integer num, Throwable th) {
                                PluginLoadFailCallback.CC.$default$onInternalFail(this, str3, num, th);
                            }
                        }).requireByUser("IMStoryImageFeedViewHolder.scanQrCode");
                    }
                };
                if (!ImFrescoHelper.LJJIIJZLJL(urlModel)) {
                    IMLog.LIZJ("urlModel invalid");
                    r3.onFailed();
                    return;
                }
                List<String> urlList = urlModel.getUrlList();
                if (urlList != null && !urlList.isEmpty()) {
                    String str2 = urlList.get(0);
                    if (!TextUtils.isEmpty(str2)) {
                        String path = Uri.parse(str2).getPath();
                        if (!TextUtils.isEmpty(path) && FileUtils.exists(path)) {
                            File fileLIZ = C1746290vR2.LIZ();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("/im/picture/tmp/");
                            sb.append(System.currentTimeMillis());
                            File file = new File(fileLIZ, StringBuilderCache.release(sb));
                            if (C1900090zR6.LJI(file)) {
                                C1900090zR6.LIZJ(path, file.getAbsolutePath());
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("copyFile succeeded: ");
                                sb2.append(file.getAbsolutePath());
                                IMLog.i(StringBuilderCache.release(sb2));
                                r3.LIZ(file.getAbsolutePath());
                                return;
                            }
                        }
                    }
                    C1746130vQm c1746130vQmLJIJJLI = ImFrescoHelper.LJIJJLI();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("expValue: { 'enable': ");
                    sb3.append(c1746130vQmLJIJJLI.LIZ);
                    sb3.append(",'firstCacheSize': ");
                    sb3.append(c1746130vQmLJIJJLI.LIZIZ);
                    sb3.append(",'secondCacheSize': ");
                    sb3.append(c1746130vQmLJIJJLI.LIZJ);
                    sb3.append(",'thirdCacheSize': ");
                    sb3.append(c1746130vQmLJIJJLI.LIZLLL);
                    IMLog.i(StringBuilderCache.release(sb3));
                    ImFrescoHelper.LJJJIL(urlModel, new InterfaceC1877440yqZ() { // from class: X.0vR0
                        public final /* synthetic */ boolean LIZIZ = false;
                        public final /* synthetic */ boolean LIZJ = false;

                        @Override // X.InterfaceC1877440yqZ
                        public final void onFailure(RuntimeException runtimeException) {
                            IMLog.LIZLLL("ImagePathHelper", "requestImage callback onFailure:", runtimeException);
                            C470940ISb.LIZIZ(new ARunnableS370S0100000_34(r3, 5));
                        }

                        @Override // X.InterfaceC1877440yqZ
                        public final void onSuccess(DataSource<CloseableReference<CloseableImage>> dataSource) throws Throwable {
                            Bitmap underlyingBitmap;
                            IMLog.i("requestImage onSuccess");
                            String strLJJII = ImFrescoHelper.LJJII(urlModel, this.LIZIZ, this.LIZJ);
                            if (!StringUtils.isEmpty(strLJJII)) {
                                String strLJIL = ImFrescoHelper.LJIL(C1740710vI2.LIZJ(), strLJJII, this.LIZIZ, this.LIZJ);
                                if (!TextUtils.isEmpty(strLJIL) && FileUtils.exists(strLJIL)) {
                                    File fileLIZ2 = C1746290vR2.LIZ();
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("/im/picture/tmp/");
                                    sb4.append(System.currentTimeMillis());
                                    File file2 = new File(fileLIZ2, StringBuilderCache.release(sb4));
                                    if (C1900090zR6.LJI(file2)) {
                                        C1900090zR6.LIZJ(strLJIL, file2.getAbsolutePath());
                                        IMLog.i("get image from disk success, getPath succeeded");
                                        C470940ISb.LIZIZ(new RunnableC1746280vR1(r3, file2.getAbsolutePath()));
                                        return;
                                    }
                                } else {
                                    IMLog.LIZJ("get image from disk success, getPath failed");
                                    C470940ISb.LIZIZ(new ARunnableS370S0100000_34(r3, 5));
                                    return;
                                }
                            }
                            IMLog.i("get image from disk fail");
                            CloseableReference<CloseableImage> result = dataSource.getResult();
                            if (result == null) {
                                IMLog.LIZJ("dataSource.getResult() null");
                                r3.onFailed();
                                return;
                            }
                            CloseableImage closeableImage = result.get();
                            if ((closeableImage instanceof CloseableBitmap) && (underlyingBitmap = ((CloseableBitmap) closeableImage).getUnderlyingBitmap()) != null) {
                                ImTask.callInBackground("ImagePathHelper_onSuccess", new ACallableS421S0100000_34(underlyingBitmap, 47)).continueWith(new AContinuationS679S0100000_34(r3, 23), Task.UI_THREAD_EXECUTOR);
                            } else {
                                IMLog.LIZJ("bitmap from dataSource is null");
                                C470940ISb.LIZIZ(new ARunnableS370S0100000_34(r3, 5));
                            }
                        }
                    });
                    return;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("urlList=");
                sb4.append(urlList);
                IMLog.LIZJ(StringBuilderCache.release(sb4));
                r3.onFailed();
            }
        }
    }

    public final void LJJIII(boolean z) throws JSONException {
        C1733920v75 c1733920v75LIZIZ;
        Message message = this.c;
        if (message != null) {
            C1733910v74 c1733910v74 = C1733910v74.a;
            String uuid = message.getUuid();
            c1733910v74.getClass();
            if (uuid != null && (c1733920v75LIZIZ = C1733910v74.LIZIZ(uuid)) != null) {
                c1733920v75LIZIZ.LJIIIZ = z;
            }
            Message message2 = this.c;
            c1733910v74.getClass();
            C1733910v74.LIZLLL(message2);
        }
    }

    public void LJJIIZ(ImageInfo imageInfo) {
        PhotoDraweeView photoDraweeView;
        Intrinsics.checkNotNullParameter(imageInfo, "imageInfo");
        SimpleDraweeView simpleDraweeViewLJIJJLI = LJIJJLI();
        if ((simpleDraweeViewLJIJJLI instanceof PhotoDraweeView) && (photoDraweeView = (PhotoDraweeView) simpleDraweeViewLJIJJLI) != null) {
            photoDraweeView.update(imageInfo.getWidth(), imageInfo.getHeight());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0vQo] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0uyG] */
    public IMStoryImageFeedViewHolder(View view, VideoViewHolderProducerParams params) {
        super(view, params);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(params, "params");
        this.r = true;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.s = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS865S0100000_34(this, 925));
        this.f10782t = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS865S0100000_34(this, 926));
        this.v = LJIJJ();
        this.w = new BaseRequestListener() { // from class: X.0vQo
            @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
            public final void onRequestSuccess(ImageRequest imageRequest, String str, boolean z) {
                super.onRequestSuccess(imageRequest, str, z);
                this.LIZ.getClass();
            }
        };
        this.x = new BaseControllerListener<ImageInfo>() { // from class: X.0uyG
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str, Throwable th) throws JSONException {
                super.onFailure(str, th);
                this.LIZ.LJJIII(false);
                if (th == null) {
                    th = new Exception();
                }
                IMLog.e("loadImage onFailure", th);
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) throws JSONException {
                ImageInfo imageInfo = (ImageInfo) obj;
                super.onFinalImageSet(str, imageInfo, animatable);
                IMLog.i("loadImage onFinalImageSet");
                if (imageInfo != null) {
                    this.LIZ.LJJIIZ(imageInfo);
                    this.LIZ.LJJII();
                    this.LIZ.LJJIII(true);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public final void LJIIJ(String downloadUrl, String str) {
        String uuid;
        StoryPictureContent storyPictureContent;
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        Message message = this.c;
        if (message != null) {
            uuid = message.getUuid();
        } else {
            uuid = null;
        }
        if (Intrinsics.areEqual(uuid, str)) {
            BaseContent baseContent = this.e;
            if ((baseContent instanceof StoryPictureContent) && (storyPictureContent = (StoryPictureContent) baseContent) != null) {
                String strLIZIZ = C1752010vaG.LIZIZ(this.c);
                IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onOriginMediaDownloadSuc originPicPath ");
                sb.append(strLIZIZ);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                LJJI(LJIJJLI(), storyPictureContent, strLIZIZ, C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache(), C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache(), true);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.AbsIMStoryTypeViewHolder
    public void LIZ(Message msg, BaseContent baseContent) {
        StoryPictureContent.MicroGameData microGameData;
        boolean z;
        Drawable drawableLIZIZ;
        ImageView imageView;
        DuxImageView duxImageView;
        String strLIZ;
        View viewInflate;
        ConstraintLayout constraintLayout;
        Intrinsics.checkNotNullParameter(msg, "msg");
        super.LIZ(msg, baseContent);
        LJIJI(msg, LJIJJLI());
        BaseContent baseContent2 = this.e;
        WaitCollShootView waitCollShootView = (WaitCollShootView) this.f10782t.getValue();
        if (waitCollShootView != null) {
            waitCollShootView.LIZJ(0, 0, 0.0f, msg, baseContent2, false, new ALambdaS236S0300000_13(msg, baseContent2, this, 24));
        }
        C1733910v74 c1733910v74 = C1733910v74.a;
        String uuid = msg.getUuid();
        c1733910v74.getClass();
        C1733920v75 c1733920v75LIZIZ = C1733910v74.LIZIZ(uuid);
        if (c1733920v75LIZIZ != null) {
            c1733920v75LIZIZ.LIZIZ = Long.valueOf(System.currentTimeMillis());
        }
        BaseContent baseContent3 = this.e;
        if (IMHamletImageShareSetting.LIZ()) {
            if ((baseContent3 instanceof StoryPictureContent) && (microGameData = ((StoryPictureContent) baseContent3).getMicroGameData()) != null) {
                if (microGameData.validAnchorType().booleanValue()) {
                    String realIconUrl = microGameData.getRealIconUrl();
                    String anchorType = microGameData.getAnchorType();
                    Intrinsics.checkNotNullExpressionValue(anchorType, "getAnchorType(...)");
                    InterfaceC575390Mak interfaceC575390MakLIZ = C782830UgY.LIZ(anchorType);
                    if (realIconUrl != null && realIconUrl.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    TextView textView = null;
                    if (z && interfaceC575390MakLIZ != null) {
                        drawableLIZIZ = interfaceC575390MakLIZ.LIZIZ(this.d);
                    } else {
                        drawableLIZIZ = null;
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.k_5_res_0x7f0a4c5e);
                    this.A = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        UtilityKotlinExtentionsKt.LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    }
                    if (this.z == null) {
                        if (this.y == null) {
                            this.y = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.q, R.id.k_6_res_0x7f0a4c5f);
                        }
                        ViewStub viewStub = this.y;
                        if (viewStub != null) {
                            viewInflate = viewStub.inflate();
                        } else {
                            viewInflate = null;
                        }
                        if (viewInflate instanceof ConstraintLayout) {
                            constraintLayout = (ConstraintLayout) viewInflate;
                        } else {
                            constraintLayout = null;
                        }
                        this.z = constraintLayout;
                    }
                    ConstraintLayout constraintLayout2 = this.z;
                    if (constraintLayout2 != null) {
                        UtilityKotlinExtentionsKt.LJIL(constraintLayout2);
                    }
                    ConstraintLayout constraintLayout3 = this.z;
                    if (constraintLayout3 != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout3, R.id.b8w)) != null) {
                        C555440Ljf c555440Ljf = new C555440Ljf(imageView);
                        c555440Ljf.LIZ("cause_IMStoryImageFeedViewHolder_bindMicroGameBtn");
                        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
                        frescoLoadParams.LIZLLL = realIconUrl;
                        frescoLoadParams.LJJIIJ = drawableLIZIZ;
                        CircleOptions.Builder builder = new CircleOptions.Builder();
                        builder.cornersRadius(UExKt.dp(4));
                        CircleOptions circleOptionsBuild = builder.build();
                        FrescoLoadParams frescoLoadParams2 = c555440Ljf.LIZ;
                        frescoLoadParams2.LJJ = circleOptionsBuild;
                        ImFrescoHelper.loadFresco(frescoLoadParams2);
                        ConstraintLayout constraintLayout4 = this.z;
                        if (constraintLayout4 != null) {
                            duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout4, R.id.b8u);
                        } else {
                            duxImageView = null;
                        }
                        this.B = duxImageView;
                        ConstraintLayout constraintLayout5 = this.z;
                        if (constraintLayout5 != null) {
                            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout5, R.id.b8y);
                        }
                        if (interfaceC575390MakLIZ != null && (strLIZ = interfaceC575390MakLIZ.LIZ(this.d)) != null && textView != null) {
                            textView.setText(strLIZ);
                        }
                        try {
                            Bitmap bitmapLJFF = ViewExtensionsKt.LJFF(LJIJJLI());
                            Bitmap bitmapLIZIZ = C2293841Ejj.LIZIZ(bitmapLJFF, 16);
                            DuxImageView duxImageView2 = this.B;
                            if (duxImageView2 != null) {
                                duxImageView2.setImageBitmap(bitmapLIZIZ);
                            }
                            bitmapLJFF.recycle();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.msg3.f.IMStoryImageFeedViewHolder", "bindMicroGameBtn", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    String schema = microGameData.getSchema();
                    Intrinsics.checkNotNullExpressionValue(schema, "getSchema(...)");
                    MiniAppServiceProxy.inst().getService().preloadMiniApp(schema);
                    ConstraintLayout constraintLayout6 = this.z;
                    if (constraintLayout6 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout6, new ACListenerS46S0200000_34(microGameData, this, 16));
                    }
                    if (Intrinsics.areEqual(microGameData.getAnchorType(), ProfileManager.VERSION)) {
                        String paramForSpecial = microGameData.getParamForSpecial();
                        Intrinsics.checkNotNullExpressionValue(paramForSpecial, "getParamForSpecial(...)");
                        String id = microGameData.getId();
                        Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                        String title = microGameData.getTitle();
                        Intrinsics.checkNotNullExpressionValue(title, "getTitle(...)");
                        LJJIFFI("mp_show", paramForSpecial, id, title);
                        return;
                    }
                    return;
                }
                return;
            }
            View view = this.A;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIJI(view);
            }
            ConstraintLayout constraintLayout7 = this.z;
            if (constraintLayout7 != null) {
                UtilityKotlinExtentionsKt.LJIJI(constraintLayout7);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00af A[PHI: r8
      0x00af: PHI (r8v7 boolean) = (r8v6 boolean), (r8v10 boolean) binds: [B:35:0x00ac, B:17:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0136 A[PHI: r8
      0x0136: PHI (r8v2 boolean) = (r8v1 boolean), (r8v4 boolean) binds: [B:57:0x0133, B:49:0x00fa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v19, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJIJI(final com.bytedance.im.core.model.Message r24, com.facebook.drawee.view.SimpleDraweeView r25) {
        /*
            Method dump skipped, instructions count: 423
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMStoryImageFeedViewHolder.LJIJI(com.bytedance.im.core.model.Message, com.facebook.drawee.view.SimpleDraweeView):void");
    }

    public static void LJJIFFI(String str, String str2, String str3, String str4) {
        String strLIZ = C12KL.LIZ();
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("_param_for_special", str2);
        c1849320y7D.LJJIFFI("mp_id", str3);
        c1849320y7D.LJJIFFI("mp_name", str4);
        c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, strLIZ);
        c1849320y7D.LJJIFFI("launch_from", "chat");
        c1849320y7D.LJJIFFI("location", "screenshot_card_view_anchor");
        C1866710yZG.LJFF(str, c1849320y7D.builder());
    }

    public final void LJJ(SimpleDraweeView pictureIv, UrlModel urlModel, String str, boolean z, boolean z2) {
        Integer numValueOf;
        String str2;
        Intrinsics.checkNotNullParameter(pictureIv, "pictureIv");
        if (urlModel == null) {
            IMLog.LIZJ("imageUrlModel null");
            return;
        }
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadImage url size ");
        List<String> urlList = urlModel.getUrlList();
        if (urlList != null) {
            numValueOf = Integer.valueOf(urlList.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(' ');
        List<String> urlList2 = urlModel.getUrlList();
        if (urlList2 != null) {
            str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList2);
        } else {
            str2 = null;
        }
        sb.append(str2);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(pictureIv);
        frescoLoadParams.setUrlModel(urlModel);
        frescoLoadParams.setUsePrivate(z);
        frescoLoadParams.setUseEncrypt(z2);
        frescoLoadParams.setLowUrl(str);
        frescoLoadParams.setFrescoDisplayListener(this.x);
        if (!C01G4.LIZ(2)) {
            frescoLoadParams.LJIILIIL = this.w;
        }
        frescoLoadParams.setPostprocessor(LJIL(pictureIv));
        frescoLoadParams.LJFF = UIUtils.getScreenWidth(pictureIv.getContext());
        frescoLoadParams.LJI = UIUtils.getScreenHeight(pictureIv.getContext());
        frescoLoadParams.LJII = 10240.0f;
        frescoLoadParams.setCallerId(this.b);
        frescoLoadParams.setAutoPlayAnimations(true);
        frescoLoadParams.setConfig(Bitmap.Config.ARGB_8888);
        ImFrescoHelper.loadFresco(frescoLoadParams);
    }

    public final void LJJI(SimpleDraweeView simpleDraweeView, StoryPictureContent storyPictureContent, String str, boolean z, boolean z2, boolean z3) {
        UrlModel url;
        if (z3) {
            url = storyPictureContent.getUrlLargeFirst();
        } else {
            url = storyPictureContent.getUrl();
        }
        this.u = C0MGX.LJ(url, str);
        String strLJJII = ImFrescoHelper.LJJII(C0MGX.LJ(storyPictureContent.getUrl("medium"), str), z, z2);
        C515560K3r.LIZ(this.c, this.u);
        LJJ(simpleDraweeView, this.u, strLJJII, z, z2);
    }
}
