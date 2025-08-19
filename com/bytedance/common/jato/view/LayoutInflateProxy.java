package com.bytedance.common.jato.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import org.xmlpull.v1.XmlPullParser;

/* loaded from: classes44.dex */
public class LayoutInflateProxy extends LayoutInflater {
    public LayoutInflater impl;

    @Override // android.view.LayoutInflater
    public Context getContext() {
        return this.impl.getContext();
    }

    @Override // android.view.LayoutInflater
    public LayoutInflater.Filter getFilter() {
        return this.impl.getFilter();
    }

    public LayoutInflateProxy(Context context) {
        super(context);
    }

    public void setImpl(LayoutInflater layoutInflater) {
        this.impl = layoutInflater;
    }

    @Override // android.view.LayoutInflater
    public LayoutInflater cloneInContext(Context context) {
        LayoutInflateProxy layoutInflateProxy = new LayoutInflateProxy(context);
        layoutInflateProxy.setImpl(this.impl.cloneInContext(context));
        return layoutInflateProxy;
    }

    @Override // android.view.LayoutInflater
    public void setFactory(LayoutInflater.Factory factory) {
        super.setFactory(factory);
        this.impl.setFactory(factory);
    }

    @Override // android.view.LayoutInflater
    public void setFactory2(LayoutInflater.Factory2 factory2) {
        super.setFactory2(factory2);
        this.impl.setFactory2(factory2);
    }

    @Override // android.view.LayoutInflater
    public void setFilter(LayoutInflater.Filter filter) {
        super.setFilter(filter);
        this.impl.setFilter(filter);
    }

    public LayoutInflateProxy(LayoutInflater layoutInflater, Context context) {
        super(layoutInflater, context);
    }

    @Override // android.view.LayoutInflater
    public View inflate(XmlPullParser xmlPullParser, ViewGroup viewGroup, boolean z) {
        return this.impl.inflate(xmlPullParser, viewGroup, z);
    }
}
