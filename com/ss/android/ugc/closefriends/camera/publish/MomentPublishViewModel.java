package com.ss.android.ugc.closefriends.camera.publish;

import X.C03AS;
import X.C1114420ezt;
import X.C1406860mbZ;
import X.C1770710w4Q;
import X.C1770950w4o;
import X.C1771030w4w;
import X.C1771850w6G;
import X.C1795780wir;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.nle.editor_jni.INLEExporter;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.mediapublic.nlesession.NLEMediaSessionPublic;
import com.ss.android.ugc.aweme.services.camera.CanvasBgMode;
import com.ss.android.ugc.aweme.services.camera.IMomentCameraImCallback;
import com.ss.android.ugc.aweme.services.camera.MomentShootInfo;
import com.ss.android.ugc.aweme.services.camera.PublishMediaType;
import com.ss.android.ugc.closefriends.camera.utils.CanvasBgResManager;
import com.ss.android.ugc.closefriends.editor.MomentEdit;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes30.dex */
public final class MomentPublishViewModel extends ViewModel implements CoroutineScope {
    public static final List<String> q = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"#FFDF80", "#FFB2D2", "#CAAFF2", "#C9E673", "#FFFFFF", "#141414"});
    public static final List<String> r = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"#CAAFF2", "#FFDF80", "#FFB2D2", "#C9E673", "#FFFFFF", "#141414"});
    public static final String s = "MomentPublishViewModel";
    public MomentShootInfo d;
    public C1770950w4o f;
    public boolean g;
    public Job l;

    /* renamed from: m, reason: collision with root package name */
    public int f13779m;
    public CanvasBgMode n;
    public NLEMediaSessionPublic o;
    public MomentEdit p;
    public final MutableLiveData<Boolean> a = new MutableLiveData<>();
    public final MutableLiveData<Boolean> b = new MutableLiveData<>();
    public String c = "";
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 317));
    public final CompositeDisposable h = new CompositeDisposable();
    public final MutableLiveData<Boolean> i = new MutableLiveData<>();
    public final C1770710w4Q j = new C1770710w4Q();
    public final CoroutineContext k = Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.k;
    }

    public final NLEEditor Zk1() {
        MomentEdit momentEdit = this.p;
        if (!(momentEdit instanceof MomentEdit) || momentEdit == null) {
            return null;
        }
        return momentEdit.LIZIZ;
    }

    public final List<String> Yk1() {
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        List<String> mutableList;
        CanvasBgResManager canvasBgResManager = CanvasBgResManager.a;
        if (!CanvasBgResManager.LIZ() || (copyOnWriteArrayList = CanvasBgResManager.b) == null || (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) copyOnWriteArrayList)) == null || mutableList.isEmpty()) {
            return null;
        }
        if (this.n == CanvasBgMode.TEXT && mutableList.size() > 3) {
            mutableList.add(0, mutableList.remove(2));
        }
        return mutableList;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        Bitmap photoBitmap;
        super.onCleared();
        this.h.clear();
        CoroutineScopeKt.cancel$default(this, null, 1, null);
        C1770950w4o c1770950w4o = this.f;
        if (c1770950w4o != null) {
            c1770950w4o.LIZ(false);
        }
        MomentShootInfo momentShootInfo = this.d;
        if (momentShootInfo != null && (photoBitmap = momentShootInfo.getPhotoBitmap()) != null && !photoBitmap.isRecycled()) {
            C1771850w6G.LJII("recycle publish preview bitmap");
            photoBitmap.recycle();
        }
        this.d = null;
    }

    public final void delete() {
        INLEExporter iNLEExporterLJIIJ;
        MutableLiveData<Boolean> mutableLiveData = this.a;
        Boolean bool = Boolean.FALSE;
        mutableLiveData.setValue(bool);
        this.b.setValue(bool);
        if (!this.g) {
            C03AS.LIZ();
            NLEMediaSessionPublic nLEMediaSessionPublic = this.o;
            if (nLEMediaSessionPublic != null && (iNLEExporterLJIIJ = nLEMediaSessionPublic.LJIIJ()) != null) {
                ((C1114420ezt) iNLEExporterLJIIJ).LJLLJ();
            }
            Job job = this.l;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            C1770950w4o c1770950w4o = this.f;
            if (c1770950w4o != null) {
                c1770950w4o.LIZ(true);
            }
            if (this.c.length() > 0) {
                C1406860mbZ.LIZ(C1795780wir.LIZ().LIZ().LIZ(this.c));
            }
        }
    }

    public final void cl1(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        MomentShootInfo momentShootInfo = this.d;
        if (momentShootInfo != null) {
            momentShootInfo.setPhotoBitmap(bitmap);
            momentShootInfo.setCanvasWidth(Integer.valueOf(bitmap.getWidth()));
            momentShootInfo.setCanvasHeight(Integer.valueOf(bitmap.getHeight()));
        }
    }

    public final void el1(IMomentCameraImCallback iMomentCameraImCallback) {
        this.g = true;
        C1770950w4o c1770950w4o = this.f;
        if (c1770950w4o == null || this.j.LIZIZ()) {
            return;
        }
        this.j.LIZ(true);
        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain().getImmediate(), null, new MomentPublishViewModel$sendLocationMedia$1(c1770950w4o, this, iMomentCameraImCallback, null), 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02d7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0309 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0219 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0263  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object al1(kotlin.coroutines.Continuation<? super java.lang.String> r18) {
        /*
            Method dump skipped, instructions count: 790
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.closefriends.camera.publish.MomentPublishViewModel.al1(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void fl1(IMomentCameraImCallback iMomentCameraImCallback, boolean z) {
        this.g = true;
        C1770950w4o c1770950w4o = this.f;
        if (c1770950w4o == null || this.j.LIZIZ()) {
            return;
        }
        this.j.LIZ(true);
        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain().getImmediate(), null, new MomentPublishViewModel$sendShootMedia$1(c1770950w4o, this, iMomentCameraImCallback, z, null), 2, null);
    }

    public final void dl1(Context context, Function1<? super Boolean, Unit> function1) {
        MomentShootInfo momentShootInfo;
        PublishMediaType sourceType;
        MomentShootInfo momentShootInfo2;
        Intrinsics.checkNotNullParameter(context, "context");
        C1770950w4o c1770950w4o = this.f;
        if (c1770950w4o != null && (momentShootInfo = this.d) != null && (sourceType = momentShootInfo.getSourceType()) != null) {
            int i = C1771030w4w.LIZ[sourceType.ordinal()];
            if (i != 1 && i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return;
                        }
                    } else {
                        C1770950w4o c1770950w4o2 = this.f;
                        if (c1770950w4o2 == null) {
                            return;
                        }
                        c1770950w4o2.LIZ(true);
                        c1770950w4o2.LIZJ(this.d, null, this.h, false);
                        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain().getImmediate(), null, new MomentPublishViewModel$saveUploadSinglePhoto$1(c1770950w4o2, function1, context, null), 2, null);
                        return;
                    }
                } else {
                    MomentShootInfo momentShootInfo3 = this.d;
                    if ((momentShootInfo3 != null && momentShootInfo3.getHasBrushEdit()) || ((momentShootInfo2 = this.d) != null && momentShootInfo2.getHasTextSticker())) {
                        Job job = this.l;
                        if (job != null && !job.isCompleted()) {
                            return;
                        }
                        this.l = BuildersKt__Builders_commonKt.launch$default(this, null, null, new MomentPublishViewModel$saveShootVideo$1(this, c1770950w4o, function1, context, null), 3, null);
                        return;
                    }
                    BuildersKt__Builders_commonKt.launch$default(this, null, null, new MomentPublishViewModel$saveShootVideo$2(c1770950w4o, function1, context, null), 3, null);
                    return;
                }
            }
            C1770950w4o c1770950w4o3 = this.f;
            if (c1770950w4o3 == null) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain().getImmediate(), null, new MomentPublishViewModel$saveShootPhotoOrBrushPic$1(c1770950w4o3, function1, context, null), 2, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ad A[PHI: r11
      0x00ad: PHI (r11v1 int) = (r11v0 int), (r11v3 int) binds: [B:32:0x00aa, B:19:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0100  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bl1(boolean r13, com.ss.android.ugc.aweme.services.camera.MomentShootInfo r14) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.closefriends.camera.publish.MomentPublishViewModel.bl1(boolean, com.ss.android.ugc.aweme.services.camera.MomentShootInfo):void");
    }

    public final void gl1(IMomentCameraImCallback iMomentCameraImCallback, int i, boolean z) {
        C1770950w4o c1770950w4o = this.f;
        if (c1770950w4o == null) {
            return;
        }
        c1770950w4o.LIZ(true);
        c1770950w4o.LIZJ(this.d, null, this.h, false);
        this.g = true;
        this.j.LIZ(true);
        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain().getImmediate(), null, new MomentPublishViewModel$sendUploadSinglePhoto$1(c1770950w4o, this, iMomentCameraImCallback, i, z, null), 2, null);
    }
}
