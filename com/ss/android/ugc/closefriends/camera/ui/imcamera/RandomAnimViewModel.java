package com.ss.android.ugc.closefriends.camera.ui.imcamera;

import X.C1795780wir;
import X.C959240axb;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import bytedance.util.BdFileUtils;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.closefriends.runtime.util.BitmapLoaderUtil;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.closefriends.camera.utils.CloseUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS112S0400000_35;
import kotlin.jvm.internal.ALambdaS258S0300000_35;
import kotlin.jvm.internal.ALambdaS350S0300000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.Job;

/* loaded from: classes30.dex */
public final class RandomAnimViewModel extends ViewModel {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f13789m = 0;
    public Job b;
    public Triple<Pair<String, String>, ? extends List<String>, ? extends List<Bitmap>> c;
    public boolean d;
    public boolean e;
    public boolean j;
    public Function0<Unit> k;
    public final int a = C959240axb.LIZ.LIZJ();
    public final MutableLiveData<Triple<Pair<String, String>, List<String>, List<Bitmap>>> f = new MutableLiveData<>();
    public final MutableLiveData<Integer> g = new MutableLiveData<>();
    public final List<MediaModel> h = new ArrayList();
    public boolean i = true;
    public final Set<String> l = new LinkedHashSet();

    public final boolean Yk1() {
        Triple<Pair<String, String>, ? extends List<String>, ? extends List<Bitmap>> triple = this.c;
        if (triple != null && triple.getThird() != null) {
            return true;
        }
        return false;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        Job job;
        Job job2;
        super.onCleared();
        this.e = true;
        this.c = null;
        this.d = false;
        Job job3 = this.b;
        if ((job3 != null && job3.isCompleted()) || (job = this.b) == null || job.isCancelled() || (job2 = this.b) == null) {
            return;
        }
        Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
    }

    public final Pair<String, String> cl1(List<Pair<String, String>> list) {
        int i;
        Pair<String, String> pair = (Pair) CollectionsKt___CollectionsKt.lastOrNull((List) list);
        if (pair == null) {
            pair = new Pair<>("", "");
        }
        int i2 = this.a;
        int size = ((ArrayList) list).size();
        if (2 <= size && size < i2) {
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            mutableList.addAll(list);
            while (true) {
                int size2 = mutableList.size();
                i = this.a;
                if (size2 >= i) {
                    break;
                }
                mutableList.addAll(list);
            }
            Pair<String, String> pair2 = (Pair) CollectionsKt___CollectionsKt.lastOrNull(mutableList.subList(0, i));
            if (pair2 == null) {
                return new Pair<>("", "");
            }
            return pair2;
        }
        return pair;
    }

    public final List<Bitmap> bl1(List<Bitmap> list) {
        int i;
        float f;
        float f2;
        if ((!list.isEmpty()) && list.size() < this.a) {
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            mutableList.addAll(list);
            while (true) {
                int size = mutableList.size();
                i = this.a;
                if (size >= i) {
                    break;
                }
                mutableList.addAll(list);
            }
            List<Bitmap> listSubList = mutableList.subList(0, i);
            Bitmap bitmap = (Bitmap) CollectionsKt___CollectionsKt.last((List) listSubList);
            int iLIZIZ = BitmapLoaderUtil.LIZIZ();
            float fFloatValue = ((Number) BitmapLoaderUtil.LIZ.getValue()).floatValue();
            Intrinsics.checkNotNullParameter(bitmap, "<this>");
            if (!bitmap.isRecycled()) {
                float f3 = iLIZIZ;
                float f4 = 0.0f;
                if (f3 > 0.0f) {
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iLIZIZ, iLIZIZ, Bitmap.Config.ARGB_8888);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    Matrix matrix = new Matrix();
                    Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                    Paint paint = new Paint(3);
                    float width = bitmap.getWidth();
                    float height = bitmap.getHeight();
                    if (width > height) {
                        f = f3 / height;
                        f4 = (f3 - (width * f)) * 0.5f;
                        f2 = 0.0f;
                    } else {
                        f = f3 / width;
                        f2 = (f3 - (height * f)) * 0.5f;
                    }
                    matrix.setScale(f, f);
                    matrix.postTranslate(MathKt__MathJVMKt.roundToInt(f4), MathKt__MathJVMKt.roundToInt(f2));
                    RectF rectF = new RectF(new Rect(0, 0, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight()));
                    canvas.drawColor(0);
                    paint.setColor(ViewCompat.MEASURED_STATE_MASK);
                    canvas.drawRoundRect(rectF, fFloatValue, fFloatValue, paint);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                    canvas.drawBitmap(bitmap, matrix, paint);
                    listSubList.remove(bitmap);
                    listSubList.add(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                }
            }
            return listSubList;
        }
        return list;
    }

    public static void dl1(RandomAnimViewModel randomAnimViewModel, Context context) {
        FragmentActivity fragmentActivity;
        if (!((ArrayList) randomAnimViewModel.h).isEmpty() && (context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && CloseUtils.LIZ(fragmentActivity) && !randomAnimViewModel.j && !randomAnimViewModel.Yk1()) {
            List<MediaModel> list = randomAnimViewModel.h;
            if (context != null) {
                randomAnimViewModel.j = true;
                List<Pair<String, String>> listEl1 = randomAnimViewModel.el1(context, list);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listEl1) {
                    Pair pair = (Pair) obj;
                    if (((CharSequence) pair.getFirst()).length() > 0 && ((CharSequence) pair.getSecond()).length() > 0) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((Pair) it.next()).getSecond());
                }
                Pair<String, String> pairCl1 = randomAnimViewModel.cl1(arrayList);
                if (arrayList2.size() == 1) {
                    if (!randomAnimViewModel.e) {
                        Triple<Pair<String, String>, List<String>, List<Bitmap>> triple = new Triple<>(pairCl1, arrayList2, CollectionsKt__CollectionsKt.emptyList());
                        randomAnimViewModel.c = triple;
                        randomAnimViewModel.f.setValue(triple);
                    }
                    randomAnimViewModel.j = false;
                    return;
                }
                Lazy lazy = BitmapLoaderUtil.LIZ;
                randomAnimViewModel.b = BitmapLoaderUtil.LIZJ(context, arrayList2, new ALambdaS258S0300000_35(randomAnimViewModel, (RandomAnimViewModel) pairCl1, (Pair<String, String>) arrayList2, (List<String>) 12));
            }
        }
    }

    public final List<Pair<String, String>> el1(Context context, List<MediaModel> list) {
        List<MediaModel> listSubList;
        ArrayList arrayList = new ArrayList();
        for (MediaModel mediaModel : list) {
            if (true ^ this.l.contains(mediaModel.getFileLocalUriPath())) {
                arrayList.add(mediaModel);
            }
        }
        List<MediaModel> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        if (!mutableList.isEmpty()) {
            list = mutableList;
        }
        if (list.size() > 1) {
            Collections.shuffle(list);
            int size = list.size();
            int i = this.a;
            if (size < i) {
                listSubList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            } else {
                listSubList = list.subList(0, i);
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSubList, 10));
            for (MediaModel mediaModel2 : listSubList) {
                String fileLocalUriPath = mediaModel2.getFileLocalUriPath();
                if (fileLocalUriPath == null) {
                    fileLocalUriPath = "";
                }
                String strConvertUriToPath = BdFileUtils.convertUriToPath(context, Uri.parse(mediaModel2.getFileLocalUriPath()));
                if (strConvertUriToPath == null) {
                    strConvertUriToPath = "";
                }
                arrayList2.add(new Pair(fileLocalUriPath, strConvertUriToPath));
            }
            return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (MediaModel mediaModel3 : list) {
            String fileLocalUriPath2 = mediaModel3.getFileLocalUriPath();
            if (fileLocalUriPath2 == null) {
                fileLocalUriPath2 = "";
            }
            String strConvertUriToPath2 = BdFileUtils.convertUriToPath(context, Uri.parse(mediaModel3.getFileLocalUriPath()));
            if (strConvertUriToPath2 == null) {
                strConvertUriToPath2 = "";
            }
            arrayList3.add(new Pair(fileLocalUriPath2, strConvertUriToPath2));
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3);
    }

    public final void al1(Context context, int i, Function0<Unit> function0) {
        if (context == null || this.d) {
            return;
        }
        this.d = true;
        C1795780wir.LIZ().LIZJ().LIZ(i, new ALambdaS350S0300000_35(this, (RandomAnimViewModel) function0, (Function0<Unit>) context, (Context) 8));
    }

    public final void fl1(Context context, Function0<Unit> function0, Function0<Unit> function02) {
        boolean z;
        FragmentActivity fragmentActivity;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && !CloseUtils.LIZ(fragmentActivity)) {
            return;
        }
        if (((ArrayList) this.h).isEmpty()) {
            if (function02 != null) {
                function02.invoke();
            }
            al1(context, 100, function0);
            return;
        }
        boolean z2 = true;
        if (function02 != null) {
            function02.invoke();
            Zk1(context, this.h, function0);
            z = true;
        } else {
            z = false;
        }
        if (this.i) {
            this.i = false;
            al1(context, -1, null);
        } else {
            z2 = z;
        }
        if (!((Boolean) ImSwitchAlbumOptExperiment.LIZ.getValue()).booleanValue() || ((ArrayList) this.h).size() != this.l.size() || z2) {
            return;
        }
        this.l.clear();
        Zk1(context, this.h, function0);
    }

    public final void Zk1(Context context, List<MediaModel> list, Function0<Unit> function0) {
        if (context == null) {
            return;
        }
        List<Pair<String, String>> listEl1 = el1(context, list);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listEl1) {
            Pair pair = (Pair) obj;
            if (((CharSequence) pair.getFirst()).length() > 0 && ((CharSequence) pair.getSecond()).length() > 0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Pair) it.next()).getSecond());
        }
        Pair<String, String> pairCl1 = cl1(arrayList);
        if (arrayList2.size() == 1) {
            if (!this.e) {
                Triple<Pair<String, String>, List<String>, List<Bitmap>> triple = new Triple<>(pairCl1, arrayList2, CollectionsKt__CollectionsKt.emptyList());
                this.c = triple;
                this.f.setValue(triple);
            }
            this.d = false;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        Lazy lazy = BitmapLoaderUtil.LIZ;
        this.b = BitmapLoaderUtil.LIZJ(context, arrayList2, new ALambdaS112S0400000_35(this, (RandomAnimViewModel) pairCl1, (Pair<String, String>) arrayList2, (List<String>) function0, (Function0<Unit>) 1));
    }
}
