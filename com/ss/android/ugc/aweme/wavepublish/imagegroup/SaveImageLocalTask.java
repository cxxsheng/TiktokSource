package com.ss.android.ugc.aweme.wavepublish.imagegroup;

import X.AbstractC753930Tb2;
import X.C0GHI;
import X.C0R93;
import X.C0T41;
import X.C0T42;
import X.C0TGN;
import X.C1893040zFj;
import X.C1G59;
import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.model.PublishImageModel;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class SaveImageLocalTask extends AbstractC753930Tb2 {
    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof C0TGN) {
                if (next != null) {
                    C0TGN c0tgn = (C0TGN) next;
                    Iterator<T> it2 = args.LIZ.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (next2 instanceof C0T41) {
                            if (next2 != null) {
                                VideoPublishEditModel videoPublishEditModel = ((C0T41) next2).LIZ;
                                if (c0tgn.LIZIZ && videoPublishEditModel != null && !videoPublishEditModel.isQuickShareToStoryPublish()) {
                                    List<PublishImageModel> list = c0tgn.LIZ;
                                    if (list != null && ((ArrayList) list).size() == 1) {
                                        Iterator it3 = ((ArrayList) c0tgn.LIZ).iterator();
                                        while (it3.hasNext()) {
                                            File file = new File(((PublishImageModel) it3.next()).getPath());
                                            if (file.exists()) {
                                                try {
                                                    StringBuilder sb = StringBuilderCache.get();
                                                    sb.append(FilesKt__UtilsKt.getNameWithoutExtension(file));
                                                    sb.append(System.currentTimeMillis());
                                                    sb.append(".jpeg");
                                                    C1893040zFj.LJFF(2, file.getAbsolutePath(), StringBuilderCache.release(sb), false, false, null);
                                                } catch (Throwable th) {
                                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.wa.ima5.sav20", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                                    C1G59.LJIIIZ(C0GHI.LIZIZ, th);
                                                }
                                            }
                                        }
                                    } else {
                                        Activity mainActivity = ActivityStack.getMainActivity();
                                        if ((mainActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) mainActivity) != null) {
                                            Intent intent = new Intent();
                                            Intrinsics.checkNotNull(videoPublishEditModel, "null cannot be cast to non-null type java.io.Serializable");
                                            intent.putExtra("args", (Serializable) videoPublishEditModel);
                                            IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().saveImageAndConvertToVideo(fragmentActivity, intent, null, "photo_post_page", AFLambdaS375S0000000_18.get$arr$(338));
                                        }
                                    }
                                }
                                ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ(null, false);
                                return;
                            }
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.EditModelContainer");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.imagegroup.ImageGroupCompileResult");
    }
}
