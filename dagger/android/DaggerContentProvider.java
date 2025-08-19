package dagger.android;

import X.InterfaceC2214751BfS;
import X.InterfaceC777600UVn;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.ContentProvider;
import dagger.internal.Preconditions;

/* loaded from: classes43.dex */
public abstract class DaggerContentProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public boolean onCreate() {
        ComponentCallbacks2 componentCallbacks2 = (Application) getContext().getApplicationContext();
        if (componentCallbacks2 instanceof InterfaceC2214751BfS) {
            InterfaceC2214751BfS interfaceC2214751BfS = (InterfaceC2214751BfS) componentCallbacks2;
            InterfaceC777600UVn<Object> interfaceC777600UVnAndroidInjector = interfaceC2214751BfS.androidInjector();
            Preconditions.LIZ(interfaceC777600UVnAndroidInjector, interfaceC2214751BfS.getClass());
            interfaceC777600UVnAndroidInjector.LJIILIIL();
            return true;
        }
        throw new RuntimeException(String.format("%s does not implement %s", componentCallbacks2.getClass().getCanonicalName(), InterfaceC2214751BfS.class.getCanonicalName()));
    }
}
