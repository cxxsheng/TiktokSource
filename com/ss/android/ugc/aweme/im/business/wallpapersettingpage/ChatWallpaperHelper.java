package com.ss.android.ugc.aweme.im.business.wallpapersettingpage;

import X.C1707880uR5;
import X.C1722330uoO;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1889790zAU;
import X.C553540Lgb;
import X.C557620LnB;
import X.C558160Lo3;
import X.C558270LoE;
import X.C558280LoF;
import X.C558860LpB;
import X.C559630LqQ;
import X.InterfaceC558320LoJ;
import Y.AConsumerS100S0100000_13;
import Y.AObjectS70S0200000_13;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.image.CloseableAnimatedImage;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.abtest.IMChatThemeEntranceSettings;
import com.ss.android.ugc.aweme.im.abtest.IMIsExistBgV1Exp;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.MessageCardRequestManager;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.ChatWallpaperHelper;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperImageHelper;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMWallpaperConfigSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import com.ss.android.ugc.aweme.im.service.model.PhotoParam;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS138S1100000_13;
import kotlin.jvm.internal.ALambdaS189S1100000_13;
import kotlin.jvm.internal.ALambdaS213S1100000_37;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes6.dex */
public final class ChatWallpaperHelper {
    public static final Map<String, WeakReference<ChatWallpaperHelper>> LJIILJJIL = new LinkedHashMap();
    public final Fragment LIZ;
    public final String LIZIZ;
    public final View LIZJ;
    public final RemoteImageView LIZLLL;
    public Boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public final TransmitHandler LJII;
    public final NextLiveData<C558270LoE> LJIIIIZZ;
    public SessionInfo LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;

    public final boolean LIZLLL() {
        if (IMIsExistBgV1Exp.LIZ()) {
            Boolean bool = this.LJ;
            if (bool != null) {
                return bool.booleanValue();
            }
            return C1722330uoO.LIZ(Boolean.FALSE, this.LIZIZ);
        }
        Boolean bool2 = this.LJ;
        if (bool2 != null) {
            return bool2.booleanValue();
        }
        return false;
    }

    public final void LJI(LifecycleOwner lifecycle, Function1<? super C558270LoE, Unit> action) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(action, "action");
        this.LJIIIIZZ.observe(lifecycle, new AObjectS70S0200000_13(action, this, 8), false);
    }

    public final void LJIILIIL(Conversation conversation, MessageCardRequestManager messageCardRequestManager) {
        String str;
        ConversationSettingInfo settingInfo;
        Map<String, String> ext;
        if (conversation != null && (settingInfo = conversation.getSettingInfo()) != null && (ext = settingInfo.getExt()) != null) {
            str = ext.get("a:background_pictures_msg_v2");
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, this.LJIIJJI)) {
            return;
        }
        this.LJIIJJI = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ChatWallpaperHelper.class.getSimpleName());
        sb.append("_updateWallpaperCardMsg");
        StringBuilderCache.release(sb);
        messageCardRequestManager.LJIIIZ();
    }

    public final void LIZJ(Conversation conversation, boolean z) {
        EncryptUrlModel encryptUrlModel;
        String strLJFF = C553540Lgb.LJFF(conversation);
        if (C558280LoF.LJI(strLJFF)) {
            this.LJIIJ = "";
            LJIIJJI(1, null);
            return;
        }
        C558160Lo3 c558160Lo3LJ = C553540Lgb.LJ(conversation);
        if (c558160Lo3LJ != null && IMExtensionsKt.isNonNullOrEmpty(c558160Lo3LJ.LIZIZ())) {
            encryptUrlModel = new EncryptUrlModel();
            encryptUrlModel.setOid(c558160Lo3LJ.LIZIZ());
            encryptUrlModel.setSkey(c558160Lo3LJ.LIZJ());
            encryptUrlModel.setMd5(c558160Lo3LJ.LIZ());
        } else {
            encryptUrlModel = null;
        }
        this.LJIIJ = strLJFF;
        if (z) {
            this.LIZJ.setBackgroundColor(C558280LoF.LIZIZ());
        }
        LIZIZ(encryptUrlModel, strLJFF, null);
    }

    public final boolean LJ(C557620LnB mobReporter, Bitmap currentBitmap) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(mobReporter, "mobReporter");
        Intrinsics.checkNotNullParameter(currentBitmap, "currentBitmap");
        SessionInfo sessionInfo = this.LJIIIZ;
        boolean z = true;
        if (sessionInfo != null && sessionInfo.getFromHalfScreen()) {
            return false;
        }
        mobReporter.LJIIIIZZ = Long.valueOf(System.currentTimeMillis());
        Integer numLJIIIZ = PlatformAbility.LIZIZ.getFamiliar().LJIIIZ(currentBitmap, null, false);
        if (numLJIIIZ != null) {
            iIntValue = numLJIIIZ.intValue();
        } else {
            iIntValue = ViewCompat.MEASURED_STATE_MASK;
        }
        float[] fArr = new float[3];
        Color.colorToHSV(iIntValue, fArr);
        if (((int) (fArr[2] * 100)) > 50) {
            z = false;
        }
        mobReporter.LJIIIZ = Long.valueOf(System.currentTimeMillis());
        return z;
    }

    public final void LJIIJJI(int i, String str) {
        boolean z;
        if (IMChatThemeEntranceSettings.LIZ()) {
            return;
        }
        C1707880uR5.LIZLLL(this.LIZLLL);
        if (i == 1) {
            this.LIZJ.setBackgroundColor(C558280LoF.LIZIZ());
            return;
        }
        if (str != null) {
            String str2 = this.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showDefaultWallpaper_");
            sb.append(i);
            StringBuilderCache.release(sb);
            WallpaperImageHelper.LJ(str2, str, null);
        }
        this.LIZLLL.setImageURI((Uri) null, (Object) null);
        NextLiveData<C558270LoE> nextLiveData = this.LJIIIIZZ;
        String str3 = this.LIZIZ;
        C558270LoE value = nextLiveData.getValue();
        if (value != null) {
            z = value.LIZJ;
        } else {
            z = false;
        }
        nextLiveData.postValue(new C558270LoE(str3, false, z, false));
    }

    public final void LJIIIIZZ(final String str, final C557620LnB c557620LnB, final String str2) {
        c557620LnB.LIZ = Long.valueOf(System.currentTimeMillis());
        if (!Fresco.hasBeenInitialized()) {
            IMLog.LIZJ("Fresco not Initialized");
            return;
        }
        if (Fresco.getImagePipeline().isInBitmapMemoryCache(Uri.parse(str))) {
            c557620LnB.LJI = 0;
        }
        this.LIZJ.setBackgroundColor(C558280LoF.LIZIZ());
        this.LIZLLL.setScaleType(ImageView.ScaleType.CENTER_CROP);
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
        imageRequestBuilderNewBuilderWithSource.setRequestPriority(Priority.HIGH);
        imageRequestBuilderNewBuilderWithSource.setLowestPermittedRequestLevel(ImageRequest.RequestLevel.FULL_FETCH);
        ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
        ImagePipeline imagePipeline = Fresco.getImagePipeline();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append("%%from=im");
        imagePipeline.fetchDecodedImage(imageRequestBuild, StringBuilderCache.release(sb)).subscribe(new BaseDataSubscriber<CloseableReference<CloseableImage>>() { // from class: com.ss.android.ugc.aweme.im.business.wallpapersettingpage.ChatWallpaperHelper$realLoadWallpaper$dataSubscriber$1
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                Throwable failureCause;
                ChatWallpaperHelper chatWallpaperHelper = this.LIZ;
                C557620LnB c557620LnB2 = c557620LnB;
                if (dataSource != null) {
                    failureCause = dataSource.getFailureCause();
                } else {
                    failureCause = null;
                }
                String str3 = str;
                chatWallpaperHelper.LIZ(c557620LnB2, 2, failureCause, str3, str2, new ALambdaS213S1100000_37((DataSource) dataSource, (DataSource<CloseableReference<CloseableImage>>) str3, (String) 8));
            }

            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onNewResultImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                boolean z;
                CloseableReference<CloseableImage> result;
                CloseableImage closeableImage;
                C1889790zAU imageResult;
                CloseableReference<Bitmap> previewBitmap;
                Bitmap underlyingBitmap;
                ChatWallpaperHelper chatWallpaperHelper = this.LIZ;
                C557620LnB c557620LnB2 = c557620LnB;
                String str3 = str;
                String str4 = str2;
                if (!chatWallpaperHelper.LIZ.isDetached()) {
                    if (dataSource != null && !dataSource.isFinished()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    Throwable failureCause = null;
                    if (z) {
                        if (dataSource != null) {
                            failureCause = dataSource.getFailureCause();
                        }
                        chatWallpaperHelper.LIZ(c557620LnB2, 5, failureCause, str3, str4, new ALambdaS213S1100000_37((DataSource) dataSource, (DataSource<CloseableReference<CloseableImage>>) str3, (String) 6));
                        return;
                    }
                    if (dataSource != null && (result = dataSource.getResult()) != null && (closeableImage = result.get()) != null) {
                        if (closeableImage instanceof CloseableBitmap) {
                            underlyingBitmap = ((CloseableBitmap) closeableImage).getUnderlyingBitmap();
                        } else if ((closeableImage instanceof CloseableAnimatedImage) && (imageResult = ((CloseableAnimatedImage) closeableImage).getImageResult()) != null && (previewBitmap = imageResult.getPreviewBitmap()) != null) {
                            underlyingBitmap = previewBitmap.get();
                        }
                        if (underlyingBitmap != null) {
                            try {
                                Bitmap bitmapCopy = underlyingBitmap.copy(underlyingBitmap.getConfig(), true);
                                if (bitmapCopy != null) {
                                    chatWallpaperHelper.LJIIL(bitmapCopy, c557620LnB2, str3, str4);
                                    return;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.wallpapersettingpage.cha15", "deadsooneresimp", "java/lang/Exception", ProfileManager.VERSION);
                                C559630LqQ.LJI(e, false, false, 14);
                            } catch (OutOfMemoryError e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.wallpapersettingpage.cha15", "deadsooneresimp", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                                IMLog iMLog = IMLog.LIZ;
                                Bitmap bitmapCopy2 = underlyingBitmap.copy(Bitmap.Config.RGB_565, true);
                                if (bitmapCopy2 != null) {
                                    chatWallpaperHelper.LJIIL(bitmapCopy2, c557620LnB2, str3, str4);
                                }
                                C559630LqQ.LJI(e2, false, false, 14);
                                if (bitmapCopy2 != null) {
                                    return;
                                }
                            }
                        }
                    }
                    if (dataSource != null) {
                        failureCause = dataSource.getFailureCause();
                    }
                    chatWallpaperHelper.LIZ(c557620LnB2, 5, failureCause, str3, str4, new ALambdaS213S1100000_37((DataSource) dataSource, (DataSource<CloseableReference<CloseableImage>>) str3, (String) 7));
                }
            }
        }, ImThreadManager.LJFF());
    }

    public final void LJIIIZ(String cid, EncryptUrlModel encryptUrlModel, long j) {
        Conversation conversationLJII;
        Intrinsics.checkNotNullParameter(cid, "cid");
        if (encryptUrlModel != null && (conversationLJII = C1723450uqC.LIZ().LJII(cid)) != null) {
            ((CompositeDisposable) this.LJIILIIL.getValue()).add(WallpaperSetHelper.LJ(cid, conversationLJII.getConversationShortId(), encryptUrlModel, 3, false, j, encryptUrlModel.getUri()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS138S1100000_13(this, cid, 23), 64), new AConsumerS100S0100000_13((Function1) AFLambdaS367S0000000_13.get$arr$(136), 64)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a9 A[PHI: r8
      0x00a9: PHI (r8v5 java.lang.String) = (r8v1 java.lang.String), (r8v0 java.lang.String) binds: [B:26:0x00a7, B:10:0x0044] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(final com.ss.android.ugc.aweme.base.model.UrlModel r6, final java.lang.String r7, java.lang.String r8) {
        /*
            r5 = this;
            java.lang.String r0 = "uri"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = com.ss.android.ugc.aweme.im.abtest.IMChatThemeEntranceSettings.LIZ()
            if (r0 == 0) goto Lc
            return
        Lc:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "displayWallpaper,uri="
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = ",url="
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r4 = "ChatWallpaperHelper"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZIZ(r4, r0)
            boolean r0 = X.C558280LoF.LJI(r7)
            if (r0 != 0) goto Le4
            X.0LnB r3 = new X.0LnB
            r3.<init>()
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r3.LIZJ = r0
            if (r8 == 0) goto L46
            int r0 = r8.length()
            if (r0 != 0) goto La9
        L46:
            X.0Lo7 r0 = com.ss.android.ugc.aweme.im.sdk.abtest.IMWallpaperConfigSetting.LIZ()
            int r0 = r0.LIZJ()
            r1 = 4
            r0 = r0 & 4
            if (r0 != r1) goto La7
            java.lang.String r0 = r5.LIZIZ
            java.lang.String r8 = com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperImageHelper.LIZIZ(r0, r7)
            boolean r0 = com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt.isNonNullOrEmpty(r8)
            if (r0 == 0) goto L87
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel
            if (r0 == 0) goto L87
            r2 = r6
            com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel r2 = (com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel) r2
            java.lang.String r0 = r2.getSkey()
            boolean r0 = com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt.isNonNullOrEmpty(r0)
            if (r0 == 0) goto L87
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r8)
            java.lang.String r0 = "%%secretKey="
            r1.append(r0)
            java.lang.String r0 = r2.getSkey()
            r1.append(r0)
            java.lang.String r8 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L87:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "displayWallpaper findUrlCache, result is :"
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZIZ(r4, r0)
            if (r8 == 0) goto Lb3
            int r0 = r8.length()
            if (r0 == 0) goto Lb3
            r0 = 0
        La3:
            r0 = r0 ^ 1
            r3.LJFF = r0
        La7:
            if (r8 == 0) goto Lb5
        La9:
            int r0 = r8.length()
            if (r0 == 0) goto Lb5
            r5.LJIIIIZZ(r8, r3, r7)
            return
        Lb3:
            r0 = 1
            goto La3
        Lb5:
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r3.LIZLLL = r0
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel
            if (r0 == 0) goto Ldb
            r2 = r6
            com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel r2 = (com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel) r2
            java.lang.String r0 = r2.getOid()
            boolean r0 = com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt.isNonNullOrEmpty(r0)
            if (r0 == 0) goto Ldb
            X.0Lo9 r1 = new X.0Lo9
            r1.<init>()
            java.lang.String r0 = ""
            r2.fetchUrlList(r0, r1)
            return
        Ldb:
            X.0LoB r0 = new X.0LoB
            r0.<init>()
            com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperImageHelper.LIZ(r7, r0)
            return
        Le4:
            r1 = 0
            r0 = 2
            r5.LJIIJJI(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.wallpapersettingpage.ChatWallpaperHelper.LIZIZ(com.ss.android.ugc.aweme.base.model.UrlModel, java.lang.String, java.lang.String):void");
    }

    public final void LJIIJ(String cid, String uri, String timestamp) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(timestamp, "timestamp");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(cid);
        if (conversationLJII != null) {
            long conversationShortId = conversationLJII.getConversationShortId();
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(timestamp);
            if (longOrNull != null) {
                if (IMWallpaperConfigSetting.LIZ().LJ() + longOrNull.longValue() < PlatformAbility.LIZIZ.getNetwork().getServerTime()) {
                    longOrNull.longValue();
                    IMLog.LIZIZ("ChatWallpaperHelper", "shareMsgClick , but share msg is expired");
                    UIUtils.displayToast(C1740710vI2.LIZJ(), R.string.__res_0x7f114cfa);
                    return;
                }
            }
            ((CompositeDisposable) this.LJIILIIL.getValue()).add(WallpaperSetHelper.LIZLLL(cid, conversationShortId, uri, null, 3, false).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS138S1100000_13(this, cid, 24), 64), new AConsumerS100S0100000_13((Function1) AFLambdaS367S0000000_13.get$arr$(138), 64)));
        }
    }

    public ChatWallpaperHelper(Fragment fragment, String conversationId, View defaultBgView, RemoteImageView wallpaperView) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(defaultBgView, "defaultBgView");
        Intrinsics.checkNotNullParameter(wallpaperView, "wallpaperView");
        this.LIZ = fragment;
        this.LIZIZ = conversationId;
        this.LIZJ = defaultBgView;
        this.LIZLLL = wallpaperView;
        LJIILJJIL.put(conversationId, new WeakReference<>(this));
        if (IMIsExistBgV1Exp.LIZ()) {
            bool = null;
        } else {
            bool = Boolean.FALSE;
        }
        this.LJ = bool;
        TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
        QmiHandler.setName2(transmitHandler, "ChatWallpaperHelper_<init>_handler");
        this.LJII = transmitHandler;
        NextLiveData<C558270LoE> nextLiveData = new NextLiveData<>();
        nextLiveData.setValue(new C558270LoE(conversationId, false, false, false));
        this.LJIIIIZZ = nextLiveData;
        this.LJIIJ = "";
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 473));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(263));
    }

    public final void LJIIL(final Bitmap bitmap, final C557620LnB c557620LnB, String str, String str2) {
        try {
            c557620LnB.LJIIJ = Long.valueOf(System.currentTimeMillis());
            final boolean zLJ = LJ(c557620LnB, bitmap);
            try {
                AsyncStackHandler.postAtFrontOfQueue(this.LJII, new Runnable() { // from class: X.0LoA
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (this.a.LIZ.isDetached()) {
                            return;
                        }
                        C1707880uR5.LJFF(this.a.LIZLLL);
                        this.a.LIZJ.setBackgroundColor(0);
                        this.a.LIZLLL.setImageBitmap(bitmap);
                        c557620LnB.LIZIZ = Long.valueOf(System.currentTimeMillis());
                        c557620LnB.LIZ(0, this.a.LIZIZ, null);
                        boolean z = zLJ;
                        C1722330uoO.LIZ = z;
                        ChatWallpaperHelper chatWallpaperHelper = this.a;
                        chatWallpaperHelper.LJIIIIZZ.postValue(new C558270LoE(chatWallpaperHelper.LIZIZ, true, z, false));
                    }
                });
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.wallpapersettingpage.cha15", "trsewalwhbitlosu", "java/lang/Exception", ProfileManager.VERSION);
                LIZ(c557620LnB, 3, e, str, str2, new ALambdaS189S1100000_13(e, str, 5));
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.wallpapersettingpage.cha15", "trsewalwhbitnot1nu", "java/lang/Exception", ProfileManager.VERSION);
            LIZ(c557620LnB, 4, e2, str, str2, new ALambdaS189S1100000_13(e2, str, 6));
        }
    }

    public final void LJII(int i, final String uri, String str, final UrlModel urlModel, PhotoParam photoParam) {
        String strLIZLLL;
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (i == 1) {
            MediaHelper.INSTANCE.getClass();
            strLIZLLL = MediaHelper.LIZLLL(photoParam);
        } else {
            strLIZLLL = str;
        }
        this.LJI = true;
        this.LJIIJ = uri;
        new Pair(uri, strLIZLLL);
        LIZIZ(urlModel, uri, strLIZLLL);
        if (i == 1) {
            final String conversationId = this.LIZIZ;
            Intrinsics.checkNotNullParameter(conversationId, "conversationId");
            if (uri.length() != 0) {
                final long jCurrentTimeMillis = System.currentTimeMillis();
                if (str != null && str.length() != 0) {
                    C558280LoF.LJIIIZ(str);
                    return;
                }
                if (urlModel instanceof EncryptUrlModel) {
                    EncryptUrlModel encryptUrlModel = (EncryptUrlModel) urlModel;
                    if (IMExtensionsKt.isNonNullOrEmpty(encryptUrlModel.getOid())) {
                        encryptUrlModel.fetchUrlList("", new InterfaceC558320LoJ(jCurrentTimeMillis, conversationId, uri, urlModel) { // from class: X.0LoC
                            public final /* synthetic */ UrlModel LIZ;
                            public final /* synthetic */ String LIZIZ;
                            public final /* synthetic */ String LIZJ;

                            @Override // X.InterfaceC558320LoJ
                            public final void onFailure(Throwable t2) {
                                Intrinsics.checkNotNullParameter(t2, "t");
                                IMLog.LIZLLL("ChatWallpaperHelper", "setNew preloadWallpaper2Memory load fail urlModel ", t2);
                            }

                            @Override // X.InterfaceC558320LoJ
                            public final void LIZ(C408980Fu1 result) {
                                String str2;
                                Intrinsics.checkNotNullParameter(result, "result");
                                List<String> listLIZIZ = result.LIZIZ();
                                if (listLIZIZ != null && (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ)) != null) {
                                    UrlModel urlModel2 = this.LIZ;
                                    String str3 = this.LIZIZ;
                                    String str4 = this.LIZJ;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(str2);
                                    sb.append("%%secretKey=");
                                    sb.append(((EncryptUrlModel) urlModel2).getSkey());
                                    String strRelease = StringBuilderCache.release(sb);
                                    WallpaperImageHelper.LJ(str3, str4, str2);
                                    C558280LoF.LJIIIZ(strRelease);
                                    return;
                                }
                                IMLog.e("ChatWallpaperHelper", "setNew preloadWallpaper2Memory load fail url model is null");
                            }

                            {
                                this.LIZ = urlModel;
                                this.LIZIZ = conversationId;
                                this.LIZJ = uri;
                            }
                        });
                        return;
                    }
                }
                WallpaperImageHelper.LIZ(uri, new InterfaceC558320LoJ(conversationId, uri, jCurrentTimeMillis) { // from class: X.0LoD
                    public final /* synthetic */ String LIZ;
                    public final /* synthetic */ String LIZIZ;

                    @Override // X.InterfaceC558320LoJ
                    public final void onFailure(Throwable t2) {
                        Intrinsics.checkNotNullParameter(t2, "t");
                        IMLog.LIZLLL("ChatWallpaperHelper", "setNew preloadWallpaper2Memory load fail ", t2);
                    }

                    @Override // X.InterfaceC558320LoJ
                    public final void LIZ(C408980Fu1 result) {
                        String str2;
                        Intrinsics.checkNotNullParameter(result, "result");
                        List<String> listLIZIZ = result.LIZIZ();
                        if (listLIZIZ != null && (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZIZ)) != null) {
                            WallpaperImageHelper.LJ(this.LIZ, this.LIZIZ, str2);
                            C558280LoF.LJIIIZ(str2);
                        } else {
                            IMLog.e("ChatWallpaperHelper", "setNew preloadWallpaper2Memory load fail url is null");
                        }
                    }
                });
            }
        }
    }

    public final void LIZ(final C557620LnB c557620LnB, final int i, final Throwable th, final String str, final String str2, final Function0<Unit> function0) {
        AsyncStackHandler.postAtFrontOfQueue(this.LJII, new Runnable() { // from class: X.0Lo8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String strRelease;
                ChatWallpaperHelper chatWallpaperHelper = this.a;
                chatWallpaperHelper.LJIIJ = "";
                chatWallpaperHelper.LJIIJJI(3, str2);
                c557620LnB.LIZIZ = Long.valueOf(System.currentTimeMillis());
                C557620LnB c557620LnB2 = c557620LnB;
                String str3 = this.a.LIZIZ;
                int i2 = i;
                Throwable th2 = th;
                if (th2 == null || (strRelease = th2.getMessage()) == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("imgUrl=");
                    sb.append(str);
                    strRelease = StringBuilderCache.release(sb);
                }
                c557620LnB2.LIZ(i2, str3, strRelease);
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
    }
}
