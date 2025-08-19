package com.ss.android.ugc.aweme.shortvideo.util.textcorrection;

import X.C0TRM;
import X.C1386110m46;
import X.C1386130m48;
import X.C703150RbK;
import X.C759580Tk9;
import X.InterfaceC1386040m3z;
import X.InterfaceC1386190m4E;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStylePopoverFactory;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS966S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class EditorContentCorrectionManager implements ByteXGenericLifecycleObserver {
    public final Context a;
    public final String b;
    public final ContentCorrectionMobUtils c;
    public final List<EditorItem> d;
    public final TextView e;
    public final View f;
    public final View g;
    public final InterfaceC1386040m3z h;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final void LIZ() {
        InterfaceC1386040m3z interfaceC1386040m3z;
        InterfaceC1386040m3z interfaceC1386040m3z2 = this.h;
        if (interfaceC1386040m3z2 != null && interfaceC1386040m3z2.isShowing() && (interfaceC1386040m3z = this.h) != null) {
            interfaceC1386040m3z.dismiss();
        }
        View view = this.g;
        if (view != null) {
            view.setTranslationX(0.0f);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        List<EditorItem> list = this.d;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                EditorItem editorItem = (EditorItem) it.next();
                C759580Tk9 c759580Tk9 = editorItem.b;
                c759580Tk9.getClass();
                c759580Tk9.LIZ.addTextChangedListener(editorItem);
                if (editorItem.b.LIZ().length() > 0) {
                    editorItem.LIZIZ();
                }
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        List<EditorItem> list = this.d;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                EditorItem editorItem = (EditorItem) it.next();
                C759580Tk9 c759580Tk9 = editorItem.b;
                c759580Tk9.getClass();
                c759580Tk9.LIZ.removeTextChangedListener(editorItem);
                QmiHandler.removeCallbacks2(editorItem.g, editorItem.h);
                Disposable disposable = editorItem.i;
                if (disposable != null) {
                    disposable.dispose();
                }
            }
        }
    }

    public EditorContentCorrectionManager(Context context, LifecycleOwner lifecycleOwner, List<C759580Tk9> editors, String creationId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(editors, "editors");
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        this.a = context;
        this.b = creationId;
        this.c = new ContentCorrectionMobUtils();
        if (ABManager.getInstance().getBooleanValue(true, "publish_title_error_correction_experiment", 31744, false) && C0TRM.LJI()) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(editors, 10));
            Iterator<C759580Tk9> it = editors.iterator();
            while (it.hasNext()) {
                arrayList.add(new EditorItem(this.a, it.next(), this.b, this.c, new ALambdaS966S0100000_29(this, 27), new ALambdaS860S0100000_29(this, 723)));
            }
            this.d = arrayList;
            View viewInflate = LayoutInflater.from(this.a).inflate(R.layout.__res_0x7f0d2c0f, (ViewGroup) null);
            this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uav);
            this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uaw);
            this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ua1);
            Activity activityLIZJ = C703150RbK.LIZJ(this.a);
            Intrinsics.checkNotNull(activityLIZJ);
            C1386130m48 c1386130m48 = new C1386130m48();
            C1386110m46 c1386110m46 = c1386130m48.LIZ;
            c1386110m46.LIZLLL = false;
            c1386110m46.LJJII = true;
            Intrinsics.checkNotNull(viewInflate);
            c1386130m48.LIZLLL(viewInflate);
            C1386110m46 c1386110m462 = c1386130m48.LIZ;
            c1386110m462.LJFF = false;
            c1386110m462.LJIIZILJ = false;
            c1386110m462.LJ = true;
            c1386110m462.LJJ = new InterfaceC1386190m4E() { // from class: X.0lz7
                @Override // X.InterfaceC1386190m4E
                public final void bubbleDismiss() {
                    this.LIZ.LIZ();
                }
            };
            this.h = CreativeStylePopoverFactory.LIZ(activityLIZJ, 1028, c1386130m48);
            lifecycleOwner.getLifecycle().addObserver(this);
        }
    }
}
