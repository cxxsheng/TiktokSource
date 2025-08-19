package com.ss.android.ugc.aweme.lancet.view;

import X.C1339350kqg;
import X.C1339470kqs;
import X.C934860aKH;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.INitaView;
import com.ss.android.ugc.aweme.experiment.ViewStubOptAB;
import com.ss.android.ugc.aweme.lancet.ViewInflateLancet;
import java.lang.ref.WeakReference;

/* loaded from: classes22.dex */
public class ViewStubLayoutInflater extends LayoutInflater {
    public static final ViewStubPreloadWhenAttachedListener attachedListener = new ViewStubPreloadWhenAttachedListener();
    public LayoutInflater impl;
    public int layoutId;
    public WeakReference<ViewStub> stub;
    public String tag;

    public static class ViewStubPreloadWhenAttachedListener implements View.OnAttachStateChangeListener {
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }

        public ViewStubPreloadWhenAttachedListener() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            if (view instanceof ViewStub) {
                ViewStub viewStub = (ViewStub) view;
                LayoutInflater layoutInflater = viewStub.getLayoutInflater();
                if (layoutInflater instanceof ViewStubLayoutInflater) {
                    ((ViewStubLayoutInflater) layoutInflater).checkViewStubStartPreload(viewStub.getLayoutResource());
                }
            }
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public ViewStubLayoutInflater(Context context) {
        super(context);
    }

    public void setImpl(LayoutInflater layoutInflater) {
        this.impl = layoutInflater;
    }

    @Override // android.view.LayoutInflater
    public LayoutInflater cloneInContext(Context context) {
        return this.impl.cloneInContext(context);
    }

    private Context getContext(ViewGroup viewGroup) {
        WeakReference<ViewStub> weakReference = this.stub;
        if (weakReference != null && weakReference.get() != null) {
            return getContext();
        }
        if (viewGroup != null) {
            return viewGroup.getContext();
        }
        return getContext();
    }

    public void checkViewStubStartPreload(int i) {
        if (i != 0 && this.tag == null) {
            this.layoutId = i;
            this.tag = C1339350kqg.LIZ.LIZ(i, getContext());
        }
    }

    public void setStub(ViewStub viewStub) {
        if (viewStub == null) {
            return;
        }
        this.stub = new WeakReference<>(viewStub);
        int layoutResource = viewStub.getLayoutResource();
        if (layoutResource == 0) {
            if ((((Number) ViewStubOptAB.LIZ.getValue()).intValue() & 1) != 0) {
                ViewStubPreloadWhenAttachedListener viewStubPreloadWhenAttachedListener = attachedListener;
                viewStub.removeOnAttachStateChangeListener(viewStubPreloadWhenAttachedListener);
                viewStub.addOnAttachStateChangeListener(viewStubPreloadWhenAttachedListener);
                return;
            }
            return;
        }
        if ((((Number) ViewStubOptAB.LIZ.getValue()).intValue() & 1) != 0) {
            this.layoutId = layoutResource;
            this.tag = C1339350kqg.LIZ.LIZ(layoutResource, getContext());
        }
    }

    public ViewStubLayoutInflater(LayoutInflater layoutInflater, Context context) {
        super(layoutInflater, context);
        this.impl = layoutInflater;
    }

    @Override // android.view.LayoutInflater
    public View inflate(int i, ViewGroup viewGroup, boolean z) {
        View globalReuseView;
        Activity activity;
        if (this.tag != null && this.layoutId == i) {
            Context context = getContext(viewGroup);
            C1339470kqs c1339470kqs = C1339350kqg.LIZ;
            String str = this.tag;
            c1339470kqs.getClass();
            INitaView nitaView = Nita.INSTANCE.getNitaView(str);
            if (nitaView instanceof C934860aKH) {
                AbsGlobalNitaView absGlobalNitaView = (AbsGlobalNitaView) nitaView;
                absGlobalNitaView.getClass();
                while (context != null && !(context instanceof Activity) && (context instanceof ContextWrapper)) {
                    Context baseContext = ((ContextWrapper) context).getBaseContext();
                    if (baseContext == context) {
                        break;
                    }
                    context = baseContext;
                }
                if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                    globalReuseView = absGlobalNitaView.getReuseViewWithActvity(i, activity, false);
                } else {
                    globalReuseView = absGlobalNitaView.getGlobalReuseView(i);
                }
                if (globalReuseView != null) {
                    return globalReuseView;
                }
            }
        }
        return ViewInflateLancet.inflate(this.impl, i, viewGroup, z, "stub");
    }
}
