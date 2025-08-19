package com.ss.android.ugc.aweme.comment.capture;

import X.C1053000dOp;
import Y.AComparatorS64S0000000_10;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import bytedance.io.BdMediaFileSystem;
import bytedance.io.BdMediaItem;
import bytedance.util.BdFileUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.capture.CommentScreenshotPopviewManager;
import com.ss.android.ugc.aweme.comment.model.ImageModel;
import com.ss.android.ugc.aweme.comment.model.ImageSource;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.experiment.CommentPopViewFrequencySettings;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS39S0000100_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes38.dex */
public final class CommentScreenshotPopviewManager$tryRefreshData$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ long a;
    public final /* synthetic */ String b;

    public CommentScreenshotPopviewManager$tryRefreshData$1(long j, String str) {
        this.a = j;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object next;
        BdMediaItem bdMediaItem;
        boolean z;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (((Boolean) CommentPopViewFrequencySettings.LIZ.getValue()).booleanValue()) {
            List<BdMediaItem> images = BdMediaFileSystem.getImages(applicationContext, null, null, "date_added", -1, -1);
            Intrinsics.checkNotNullExpressionValue(images, "getImages(...)");
            bdMediaItem = (BdMediaItem) CollectionsKt___CollectionsKt.firstOrNull(SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.take(SequencesKt___SequencesKt.sortedWith(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(images), new ALambdaS39S0000100_42(this.a, 1)), new AComparatorS64S0000000_10(12)), 10)));
        } else {
            List<BdMediaItem> images2 = BdMediaFileSystem.getImages(applicationContext, null, null, "date_added DESC", 1, 0);
            Intrinsics.checkNotNullExpressionValue(images2, "getImages(...)");
            long j = this.a;
            Iterator<T> it = images2.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((BdMediaItem) next).f5104m < j) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            bdMediaItem = (BdMediaItem) next;
        }
        if (bdMediaItem != null) {
            long j2 = this.a;
            String str = this.b;
            final String strConvertUriToPath = BdFileUtils.convertUriToPath(applicationContext, bdMediaItem.getUri());
            final String str2 = "";
            if (strConvertUriToPath == null) {
                strConvertUriToPath = "";
            }
            if (Intrinsics.areEqual(CommentScreenshotPopviewManager.LJI, strConvertUriToPath)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CommentScreenshot: The path already used, ");
                sb.append(CommentScreenshotPopviewManager.LJI);
                C1053000dOp.LJFF(StringBuilderCache.release(sb));
                return;
            }
            CommentScreenshotPopviewManager.LIZ.getClass();
            boolean zLJJLIIIJLLLLLLLZ = ((IPoiService) CommentScreenshotPopviewManager.LIZIZ.getValue()).LJJLIIIJLLLLLLLZ(strConvertUriToPath);
            long j3 = j2 - bdMediaItem.f5104m;
            if (j3 < 8000) {
                z = true;
            } else {
                z = false;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("CommentScreenshot：tryRefreshData, path: ");
            sb2.append(zLJJLIIIJLLLLLLLZ);
            sb2.append(", interval: ");
            sb2.append(j3);
            sb2.append(", time: ");
            sb2.append(z);
            C1053000dOp.LJI(StringBuilderCache.release(sb2));
            if (zLJJLIIIJLLLLLLLZ && z) {
                CommentScreenshotPopviewManager.LJI = strConvertUriToPath;
                final int i = bdMediaItem.h;
                final int i2 = bdMediaItem.i;
                String str3 = bdMediaItem.e;
                String str4 = bdMediaItem.b;
                if (str3 != null && str3.length() != 0) {
                    if (StringsKt__StringsKt.contains((CharSequence) str3, (CharSequence) "image", true)) {
                        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str3, new String[]{"image/"}, false, 0, 6, (Object) null);
                        if (listSplit$default.size() > 1) {
                            str2 = (String) listSplit$default.get(1);
                        }
                    } else if (StringsKt__StringsKt.contains((CharSequence) str3, (CharSequence) UGCMonitor.TYPE_VIDEO, true)) {
                        List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) str3, new String[]{"video/"}, false, 0, 6, (Object) null);
                        if (listSplit$default2.size() > 1) {
                            str2 = (String) listSplit$default2.get(1);
                        }
                    }
                } else if (str4 != null && str4.length() != 0) {
                    try {
                        String strSubstring = str4.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) str4, ".", 0, false, 6, (Object) null) + 1, str4.length());
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        str2 = strSubstring;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.uti.com270", "gmedfisuf", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("CommentScreenshot: get file suffix failed ");
                        sb3.append(e.getMessage());
                        Ensure.ensureNotReachHere(StringBuilderCache.release(sb3));
                    }
                }
                if (i > 0 && i2 > 0) {
                    ThreadUtils.LIZIZ(new Runnable() { // from class: X.0dMO
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            FragmentActivity fragmentActivity;
                            ImageModel imageModel = new ImageModel();
                            imageModel.setFormat(str2);
                            imageModel.setUrlList(CollectionsKt__CollectionsKt.arrayListOf(C1044620dBJ.LJFF(strConvertUriToPath)));
                            imageModel.setSources(ImageSource.SCREENSHOT);
                            imageModel.setWidth(Integer.valueOf(i));
                            imageModel.setHeight(Integer.valueOf(i2));
                            CommentScreenshotPopviewManager commentScreenshotPopviewManager = CommentScreenshotPopviewManager.LIZ;
                            CommentScreenshotPopviewManager.LJ = new C1051480dMN(imageModel, strConvertUriToPath, System.currentTimeMillis());
                            CommentScreenshotPopviewManager.LIZ.getClass();
                            CommentService.LIZ.getClass();
                            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                            AppMonitor appMonitor = AppMonitor.INSTANCE;
                            if (commentServiceLLLL.LLJZ(appMonitor.getCurrentActivity())) {
                                C1053000dOp.LJI("CommentScreenshot: Comment list has already shown, try show pop view");
                                Activity currentActivity = appMonitor.getCurrentActivity();
                                if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
                                    CommentServiceImpl.LLLL().LLJJI(fragmentActivity);
                                }
                            }
                        }
                    });
                    return;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("CommentScreenshot: width or height less than 0, width-");
                sb4.append(i);
                sb4.append(", height-");
                sb4.append(i2);
                C1053000dOp.LJI(StringBuilderCache.release(sb4));
                return;
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("CommentScreenshot: tryRefreshData but verify failed, interval: ");
            sb5.append(j3);
            sb5.append(", path: ");
            sb5.append(strConvertUriToPath);
            sb5.append(", oldPath: ");
            sb5.append(str);
            Ensure.ensureNotReachHere(new Exception(StringBuilderCache.release(sb5)), "comment_screenshot_verify_failed");
        }
    }
}
