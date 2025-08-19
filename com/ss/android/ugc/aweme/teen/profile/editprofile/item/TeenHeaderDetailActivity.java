package com.ss.android.ugc.aweme.teen.profile.editprofile.item;

import X.C0G0D;
import X.C0L5O;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C536690KuW;
import X.C819590Vyk;
import X.InterfaceC536710KuY;
import android.content.Intent;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.widget.FixedRatioFrameLayout;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.AvatarUri;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.profile.presenter.TeenUserPresenter;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.aweme.views.AutoRTLImageView;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.ALambdaS27S0001000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes5.dex */
public final class TeenHeaderDetailActivity extends AmeActivity implements InterfaceC536710KuY, C0L5O {
    public static final /* synthetic */ int u = 0;
    public AutoRTLImageView a;
    public RemoteImageView b;
    public View c;
    public FixedRatioFrameLayout d;
    public ViewGroup e;
    public ImageView f;
    public ImageView g;
    public View h;
    public View i;
    public TextView j;
    public float k;
    public Bitmap l;

    /* renamed from: m, reason: collision with root package name */
    public User f12991m;
    public boolean n = true;
    public boolean o = true;
    public String[] p;
    public ImageRequest[] q;
    public C536690KuW r;
    public TeenUserPresenter s;

    /* renamed from: t, reason: collision with root package name */
    public String f12992t;

    @Override // X.C0L5O
    public final void onAllUpdateFinish(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.__res_0x7f0102f3);
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.te.pr.edi2.it.TeenHeaderDetailActivity", "com_ss_android_ugc_aweme_teen_profile_editprofile_item_TeenHeaderDetailActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.te.pr.edi2.it.TeenHeaderDetailActivity", "com_ss_android_ugc_aweme_teen_profile_editprofile_item_TeenHeaderDetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String Z3() {
        /*
            r6 = this;
            com.facebook.imagepipeline.request.ImageRequest[] r1 = r6.q
            if (r1 == 0) goto Ld
            int r0 = r1.length
            if (r0 == 0) goto Ld
            r0 = 0
        L8:
            java.lang.String r5 = ""
            if (r0 == 0) goto Lf
            return r5
        Ld:
            r0 = 1
            goto L8
        Lf:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.util.Iterator r4 = kotlin.jvm.internal.ArrayIteratorKt.iterator(r1)
        L16:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L6b
            java.lang.Object r3 = r4.next()
            com.facebook.imagepipeline.request.ImageRequest r3 = (com.facebook.imagepipeline.request.ImageRequest) r3
            if (r3 == 0) goto L16
            com.facebook.imagepipeline.cache.DefaultCacheKeyFactory r0 = com.facebook.imagepipeline.cache.DefaultCacheKeyFactory.getInstance()
            r2 = 0
            com.facebook.cache.common.CacheKey r1 = r0.getEncodedCacheKey(r3, r2)
            com.facebook.imagepipeline.core.ImagePipelineFactory r0 = com.facebook.imagepipeline.core.ImagePipelineFactory.getInstance()
            com.facebook.cache.disk.FileCache r0 = r0.getMainFileCache()
            boolean r0 = r0.hasKey(r1)
            if (r0 == 0) goto L69
            com.facebook.imagepipeline.cache.DefaultCacheKeyFactory r0 = com.facebook.imagepipeline.cache.DefaultCacheKeyFactory.getInstance()
            com.facebook.cache.common.CacheKey r1 = r0.getEncodedCacheKey(r3, r2)
            com.facebook.imagepipeline.core.ImagePipelineFactory r0 = com.facebook.imagepipeline.core.ImagePipelineFactory.getInstance()
            com.facebook.cache.disk.FileCache r0 = r0.getMainFileCache()
            com.facebook.binaryresource.BinaryResource r0 = r0.getResource(r1)
            if (r0 == 0) goto L69
            com.facebook.binaryresource.FileBinaryResource r0 = (com.facebook.binaryresource.FileBinaryResource) r0
            java.io.File r0 = r0.getFile()
            if (r0 == 0) goto L69
            java.lang.String r1 = r0.getAbsolutePath()
            java.lang.String r0 = "getAbsolutePath(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
        L62:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L16
            return r1
        L69:
            r1 = r5
            goto L62
        L6b:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.profile.editprofile.item.TeenHeaderDetailActivity.Z3():java.lang.String");
    }

    @Override // X.InterfaceC536710KuY
    public final void onChooseAvatarSuccess(String str) {
        this.f12992t = str;
        C536690KuW c536690KuW = this.r;
        if (c536690KuW != null) {
            Intrinsics.checkNotNull(c536690KuW);
            c536690KuW.uploadAvatar();
        }
    }

    @Override // X.InterfaceC536710KuY
    public final void onAvatarUploadFailed(Exception exc) {
        C536690KuW c536690KuW;
        if (isViewValid() && (c536690KuW = this.r) != null) {
            Intrinsics.checkNotNull(c536690KuW);
            c536690KuW.dismissProgressDialog();
            C819590Vyk.LJFF(this, exc, R.string.__res_0x7f11895f);
        }
    }

    public final ImageRequest Y3(String str) {
        int i;
        int i2;
        ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
        imageDecodeOptionsBuilder.setBitmapConfig(Bitmap.Config.RGB_565);
        imageDecodeOptionsBuilder.setDecodeAllFrames(false);
        ImageDecodeOptions imageDecodeOptions = new ImageDecodeOptions(imageDecodeOptionsBuilder);
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
        imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptions);
        Uri uri = Uri.parse(str);
        if (FileHelper.LIZ(uri.getPath())) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(uri.getPath(), options);
            int i3 = options.outWidth;
            int i4 = options.outHeight;
            if (i3 <= 720 && i4 <= 1280) {
                i = 1;
            } else {
                int i5 = i3 >> 1;
                int i6 = i4 >> 1;
                i = 1;
                while (i5 / i > 720 && i6 / i > 1280) {
                    i <<= 1;
                }
            }
            int[] iArr = {i3 >> i, i4 >> i};
            int i7 = iArr[0];
            if (i7 > 0 && (i2 = iArr[1]) > 0) {
                imageRequestBuilderNewBuilderWithSource.setResizeOptions(new ResizeOptions(i7, i2));
            }
        }
        ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
        Intrinsics.checkNotNullExpressionValue(imageRequestBuild, "build(...)");
        return imageRequestBuild;
    }

    @Override // X.InterfaceC536710KuY
    public final void onAvatarUploadSuccess(AvatarUri avatarUri) {
        C536690KuW c536690KuW = this.r;
        Intrinsics.checkNotNull(c536690KuW);
        c536690KuW.dismissProgressDialog();
        if (avatarUri == null) {
            DmtToast.makeNeutralToast(this, getString(R.string.__res_0x7f11895f)).show();
            return;
        }
        HashMap map = new HashMap();
        map.put("avatar_uri", avatarUri.getUri());
        TeenUserPresenter teenUserPresenter = this.s;
        if (teenUserPresenter != null) {
            teenUserPresenter.LIZ(4, map);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("file://");
        sb.append(this.f12992t);
        Uri uri = Uri.parse(StringBuilderCache.release(sb));
        Fresco.getImagePipeline().evictFromCache(uri);
        X3(this.b, false, uri.toString());
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, newConfig);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.edi2.it.TeenHeaderDetailActivity", "INVOKESPECIAL_com_ss_android_ugc_aweme_teen_profile_editprofile_item_TeenHeaderDetailActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(UIUtils.getScreenWidth(this), UIUtils.getScreenHeight(this));
        FixedRatioFrameLayout fixedRatioFrameLayout = this.d;
        if (fixedRatioFrameLayout != null) {
            UiExtKt.LIZLLL(fixedRatioFrameLayout, new ALambdaS27S0001000_12(iCoerceAtMost, 6));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0214  */
    /* JADX WARN: Type inference failed for: r0v77, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r8) {
        /*
            Method dump skipped, instructions count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.profile.editprofile.item.TeenHeaderDetailActivity.onCreate(android.os.Bundle):void");
    }

    @Override // X.C0L5O
    public final void onHitIllegalMsg(String str, boolean z) {
        if (!isViewValid()) {
            return;
        }
        C536690KuW c536690KuW = this.r;
        Intrinsics.checkNotNull(c536690KuW);
        c536690KuW.dismissProgressDialog();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        DmtToast.makeNeutralToast(getApplicationContext(), str).show();
        if (z) {
            finish();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), TeenHeaderDetailActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // X.C0L5O
    public final void onUserUpdateFailed(Exception exc, int i) {
        if (isViewValid() && this.s != null && this.r != null) {
            if (!NetworkUtils.isNetworkAvailable(this)) {
                DmtToast.makeNeutralToast(this, getString(R.string.__res_0x7f11891f)).show();
                return;
            }
            if (4 == i) {
                C536690KuW c536690KuW = this.r;
                Intrinsics.checkNotNull(c536690KuW);
                c536690KuW.dismissProgressDialog();
            } else if (i == 116) {
                return;
            }
            C819590Vyk.LJFF(this, exc, R.string.__res_0x7f11891f);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("TeenHeaderDetailActivity");
        }
        super.onActivityResult(i, i2, intent);
        C536690KuW c536690KuW = this.r;
        if (c536690KuW != null) {
            c536690KuW.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // X.C0L5O
    public final void onUserUpdateSuccess(User data, int i, String str) {
        List<String> urlList;
        Intrinsics.checkNotNullParameter(data, "data");
        if (i == 4) {
            if (data.getAvatarMedium() != null) {
                RemoteImageView remoteImageView = this.b;
                UrlModel avatarMedium = data.getAvatarMedium();
                if (avatarMedium != null) {
                    urlList = avatarMedium.getUrlList();
                } else {
                    urlList = null;
                }
                String[] strArr = (String[]) C0G0D.LIZIZ(urlList).toArray(new String[0]);
                X3(remoteImageView, false, (String[]) Arrays.copyOf(strArr, strArr.length));
            } else {
                FrescoHelper.LJIIJJI(data.getAvatarMedium(), this.b);
            }
            DmtToast.makeNeutralToast(getApplicationContext(), getString(R.string.__res_0x7f1189d8)).show();
        }
        C536690KuW c536690KuW = this.r;
        if (c536690KuW != null) {
            Intrinsics.checkNotNull(c536690KuW);
            c536690KuW.dismissProgressDialog();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void X3(com.ss.android.ugc.aweme.base.ui.RemoteImageView r8, boolean r9, java.lang.String... r10) {
        /*
            r7 = this;
            if (r8 != 0) goto L3
            return
        L3:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r4 = 0
            r1 = 1
            if (r9 == 0) goto L16
            com.ss.android.ugc.aweme.profile.model.User r0 = r7.f12991m
            if (r0 == 0) goto La7
            int r0 = r0.getMinorHeadAuditStatus()
            if (r0 != r1) goto La7
        L16:
            if (r10 == 0) goto L31
            int r0 = r10.length
            if (r0 == 0) goto L31
            int r3 = r10.length
            r2 = 0
        L1d:
            if (r2 >= r3) goto L31
            r1 = r10[r2]
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r1)
            if (r0 != 0) goto L2e
            com.facebook.imagepipeline.request.ImageRequest r0 = r7.Y3(r1)
            r5.add(r0)
        L2e:
            int r2 = r2 + 1
            goto L1d
        L31:
            r2 = 0
            if (r9 == 0) goto L7d
            com.ss.android.ugc.aweme.profile.model.User r0 = r7.f12991m
            if (r0 == 0) goto L7b
            com.ss.android.ugc.aweme.base.model.UrlModel r0 = com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt.LIZJ(r0)
            if (r0 == 0) goto L7b
            java.util.List r0 = r0.getUrlList()
            java.util.List r0 = X.C0G0D.LIZIZ(r0)
            com.facebook.imagepipeline.core.ImagePipeline r6 = com.facebook.drawee.backends.pipeline.Fresco.getImagePipeline()
            java.util.Iterator r3 = r0.iterator()
        L4e:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L7b
            java.lang.Object r1 = r3.next()
            java.lang.String r1 = (java.lang.String) r1
            android.net.Uri r0 = android.net.Uri.parse(r1)
            boolean r0 = r6.isInBitmapMemoryCache(r0)
            if (r0 == 0) goto L4e
        L64:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L6e
            com.facebook.imagepipeline.request.ImageRequest r2 = r7.Y3(r1)
        L6e:
            boolean r0 = X.C619602Nb.LIZ(r5)
            if (r0 == 0) goto L7d
            r0 = 2131241113(0x7f082899, float:1.809858E38)
            com.ss.android.ugc.aweme.base.FrescoHelper.bindDrawableResource(r8, r0)
            return
        L7b:
            r1 = r2
            goto L64
        L7d:
            com.facebook.imagepipeline.request.ImageRequest[] r0 = new com.facebook.imagepipeline.request.ImageRequest[r4]
            java.lang.Object[] r0 = r5.toArray(r0)
            com.facebook.imagepipeline.request.ImageRequest[] r0 = (com.facebook.imagepipeline.request.ImageRequest[]) r0
            r7.q = r0
            com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder r1 = com.facebook.drawee.backends.pipeline.Fresco.newDraweeControllerBuilder()
            com.facebook.imagepipeline.request.ImageRequest[] r0 = r7.q
            r1.setFirstAvailableImageRequests(r0)
            com.facebook.drawee.interfaces.DraweeController r0 = r8.getController()
            r1.setOldController(r0)
            r1.setAutoPlayAnimations(r4)
            if (r2 == 0) goto L9f
            r1.setLowResImageRequest(r2)
        L9f:
            com.facebook.drawee.controller.AbstractDraweeController r0 = r1.build()
            r8.setController(r0)
            return
        La7:
            boolean r0 = com.ss.android.ugc.aweme.setting.TiktokSkinHelper.isNightMode()
            if (r0 == 0) goto Lb4
            r0 = 2131254607(0x7f085d4f, float:1.812595E38)
        Lb0:
            com.ss.android.ugc.aweme.base.FrescoHelper.bindDrawableResource(r8, r0)
            return
        Lb4:
            r0 = 2131254608(0x7f085d50, float:1.8125951E38)
            goto Lb0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.profile.editprofile.item.TeenHeaderDetailActivity.X3(com.ss.android.ugc.aweme.base.ui.RemoteImageView, boolean, java.lang.String[]):void");
    }
}
