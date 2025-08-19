package com.ss.android.ugc.aweme.photo.jump.tasks;

import X.AbstractC753930Tb2;
import X.C0R8G;
import X.C0R93;
import X.C0R9E;
import X.C0R9I;
import X.C0RJY;
import X.C0T42;
import X.C2268221DjV;
import X.C540660L2f;
import X.C695970RBo;
import X.C696000RBr;
import X.InterfaceC694670R6o;
import X.InterfaceC753170TZo;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import bytedance.util.BdFileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.newmoment.NewMomentEnterEditParam;
import com.ss.android.ugc.aweme.property.AICreationSupportMainCamera;
import com.ss.android.ugc.aweme.property.AICreationSupportMainCameraReplaceUploadedImage;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.aigc.AICreationMainCameraData;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS94S0400000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class Jump2EditActivityTask extends AbstractC753930Tb2 {
    public static final /* synthetic */ int e = 0;
    public final FragmentActivity a;
    public final LifecycleOwner b;
    public final Function0<InterfaceC694670R6o> c;
    public long d;

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        C0R8G c0r8g;
        Object next;
        Set<String> setKeySet;
        String localPath;
        Map<String, Integer> uploadedMaterialPathList;
        int i;
        int i2;
        String str;
        String str2;
        float fAu;
        Pair<Float, Float> pairH20;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            c0r8g = null;
            pairH20 = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C695970RBo) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next != null) {
            Intent intent = ((C695970RBo) next).LIZ;
            intent.putExtra("extra_edit_start_activity_time", System.currentTimeMillis());
            Iterator<T> it2 = args.LIZ.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (next2 instanceof Long) {
                    if (next2 != null) {
                        this.d = ((Long) next2).longValue();
                        Iterator<T> it3 = args.LIZ.iterator();
                        while (true) {
                            if (!it3.hasNext()) {
                                break;
                            }
                            Object next3 = it3.next();
                            if (next3 instanceof C0RJY) {
                                if (next3 != null) {
                                    C0RJY c0rjy = (C0RJY) next3;
                                    Iterator<T> it4 = args.LIZ.iterator();
                                    while (true) {
                                        if (!it4.hasNext()) {
                                            break;
                                        }
                                        Object next4 = it4.next();
                                        if (next4 instanceof ShortVideoContext) {
                                            if (next4 != null) {
                                                ShortVideoContext shortVideoContext = (ShortVideoContext) next4;
                                                Iterator<T> it5 = args.LIZ.iterator();
                                                while (true) {
                                                    if (!it5.hasNext()) {
                                                        break;
                                                    }
                                                    Object next5 = it5.next();
                                                    if (next5 instanceof C0R9E) {
                                                        if (next5 != null) {
                                                            C0R9E c0r9e = (C0R9E) next5;
                                                            Iterator<T> it6 = args.LIZ.iterator();
                                                            while (true) {
                                                                if (!it6.hasNext()) {
                                                                    break;
                                                                }
                                                                Object next6 = it6.next();
                                                                if (next6 instanceof C695970RBo) {
                                                                    if (next6 != null) {
                                                                        NewMomentEnterEditParam newMomentEnterEditParam = ((C695970RBo) next6).LIZJ;
                                                                        intent.putExtra("use_take_photo_hd", shortVideoContext.P6);
                                                                        if (newMomentEnterEditParam != null) {
                                                                            InterfaceC753170TZo interfaceC753170TZoLJJIIJ = C2268221DjV.LIZ().LJJIIJ();
                                                                            FragmentActivity fragmentActivity = this.a;
                                                                            C0R8G c0r8g2 = c0r9e.LIZ;
                                                                            if (c0r8g2 != null) {
                                                                                i = c0r8g2.LIZ;
                                                                                i2 = c0r8g2.LIZIZ;
                                                                                str = c0r8g2.LIZJ;
                                                                                str2 = c0r8g2.LIZJ;
                                                                            } else {
                                                                                i = 0;
                                                                                i2 = 0;
                                                                                str = null;
                                                                                str2 = null;
                                                                            }
                                                                            RecordRatioApiComponent recordRatioApi = newMomentEnterEditParam.getRecordRatioApi();
                                                                            if (recordRatioApi != null) {
                                                                                fAu = recordRatioApi.Au();
                                                                            } else {
                                                                                fAu = 1.0f;
                                                                            }
                                                                            RecordRatioApiComponent recordRatioApi2 = newMomentEnterEditParam.getRecordRatioApi();
                                                                            if (recordRatioApi2 != null) {
                                                                                pairH20 = recordRatioApi2.H20();
                                                                            }
                                                                            String str3 = str2;
                                                                            interfaceC753170TZoLJJIIJ.LIZLLL(fragmentActivity, newMomentEnterEditParam.copy(i, i2, newMomentEnterEditParam.resolution, newMomentEnterEditParam.challenge, newMomentEnterEditParam.beautyMetadata, newMomentEnterEditParam.filterBean, str, newMomentEnterEditParam.isFromUpload, fAu, newMomentEnterEditParam.tabName, str3, newMomentEnterEditParam.extraUploadText, newMomentEnterEditParam.isMainMode, newMomentEnterEditParam.cameraDirection, newMomentEnterEditParam.zoomType, pairH20, newMomentEnterEditParam.newMomentDraftModel), shortVideoContext);
                                                                        } else {
                                                                            C0R9I.LIZIZ("enter infini edit page from: shoot dag");
                                                                            if (shortVideoContext.LJIIJJI().isOpen() && !TextUtils.isEmpty(shortVideoContext.LJIIJJI().getVideoPath()) && !TextUtils.isEmpty(shortVideoContext.LJIIJJI().getPhotoPath())) {
                                                                                C696000RBr.LIZ(this.a, this.d, shortVideoContext, intent, this.b, new ALambdaS94S0400000_16(c0r9e, intent, shortVideoContext, c0rjy, 7));
                                                                            } else {
                                                                                AICreationMainCameraData mainCamera = shortVideoContext.LIZJ().getMainCamera();
                                                                                if (mainCamera != null && (uploadedMaterialPathList = mainCamera.getUploadedMaterialPathList()) != null) {
                                                                                    setKeySet = uploadedMaterialPathList.keySet();
                                                                                } else {
                                                                                    setKeySet = null;
                                                                                }
                                                                                if (AICreationSupportMainCamera.LIZ() && AICreationSupportMainCameraReplaceUploadedImage.LIZ() && setKeySet != null && !setKeySet.isEmpty()) {
                                                                                    if (FileAdapterUtils.LJIJJLI((String) CollectionsKt___CollectionsKt.first(setKeySet))) {
                                                                                        localPath = BdFileUtils.convertUriToPath(this.a, Uri.parse((String) CollectionsKt___CollectionsKt.firstOrNull(setKeySet)));
                                                                                    } else {
                                                                                        Object objFirst = CollectionsKt___CollectionsKt.first(setKeySet);
                                                                                        Intrinsics.checkNotNull(objFirst);
                                                                                        localPath = (String) objFirst;
                                                                                    }
                                                                                    StringBuilder sb = StringBuilderCache.get();
                                                                                    sb.append("ai creation main camera, realPath = ");
                                                                                    sb.append(localPath);
                                                                                    C0R9I.LIZIZ(StringBuilderCache.release(sb));
                                                                                    int[] iArrLIZLLL = C540660L2f.LIZLLL(localPath);
                                                                                    if (iArrLIZLLL != null) {
                                                                                        C0R8G c0r8g3 = c0r9e.LIZ;
                                                                                        if (c0r8g3 != null) {
                                                                                            int i3 = iArrLIZLLL[0];
                                                                                            int i4 = iArrLIZLLL[1];
                                                                                            Intrinsics.checkNotNull(localPath);
                                                                                            Bitmap bitmap = c0r8g3.LIZLLL;
                                                                                            String fromScene = c0r8g3.LJ;
                                                                                            int i5 = c0r8g3.LJFF;
                                                                                            boolean z = c0r8g3.LJI;
                                                                                            String shootBy = c0r8g3.LJII;
                                                                                            String str4 = c0r8g3.LJIIIIZZ;
                                                                                            String str5 = c0r8g3.LJIIIZ;
                                                                                            Intrinsics.checkNotNullParameter(localPath, "localPath");
                                                                                            Intrinsics.checkNotNullParameter(fromScene, "fromScene");
                                                                                            Intrinsics.checkNotNullParameter(shootBy, "shootBy");
                                                                                            c0r8g = new C0R8G(i3, i4, localPath, bitmap, fromScene, i5, z, shootBy, str4, str5);
                                                                                        }
                                                                                        c0r9e.LIZ = c0r8g;
                                                                                    }
                                                                                }
                                                                                C696000RBr.LIZ(this.a, this.d, shortVideoContext, intent, this.b, new ALambdaS94S0400000_16(c0r9e, intent, shortVideoContext, c0rjy, 8));
                                                                            }
                                                                        }
                                                                        InterfaceC694670R6o interfaceC694670R6oInvoke = this.c.invoke();
                                                                        if (interfaceC694670R6oInvoke != null) {
                                                                            interfaceC694670R6oInvoke.jN();
                                                                        }
                                                                        ((WaveNode.StartNodeCallback) nodeCallback).LIZIZ("", false);
                                                                        return;
                                                                    }
                                                                }
                                                            }
                                                            throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.photo.editframe.SingleImagePreloadIntentInfo");
                                                        }
                                                    }
                                                }
                                                throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.photo.jump.tasks.PhotoTakeTaskWithTwoFrames.TakePhotoResult");
                                            }
                                        }
                                    }
                                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.ShortVideoContext");
                                }
                            }
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.photo.jump.ShootPhotoBaseParams");
                    }
                }
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.photo.editframe.SingleImagePreloadIntentInfo");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Jump2EditActivityTask(FragmentActivity activity, LifecycleOwner lifecycleOwner, Function0<? extends InterfaceC694670R6o> creationXBizRecordApi) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(creationXBizRecordApi, "creationXBizRecordApi");
        this.a = activity;
        this.b = lifecycleOwner;
        this.c = creationXBizRecordApi;
    }
}
