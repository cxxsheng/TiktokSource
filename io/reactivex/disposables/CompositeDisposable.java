package io.reactivex.disposables;

import X.C1634030sVy;
import X.C19882812k3;
import X.InterfaceC1633950sVq;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.ArrayList;

/* loaded from: classes27.dex */
public final class CompositeDisposable implements Disposable, InterfaceC1633950sVq {
    public volatile boolean disposed;
    public C1634030sVy<Disposable> resources;

    public CompositeDisposable() {
    }

    @Override // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return this.disposed;
    }

    public void clear() {
        if (this.disposed) {
            return;
        }
        synchronized (this) {
            if (this.disposed) {
                return;
            }
            C1634030sVy<Disposable> c1634030sVy = this.resources;
            this.resources = null;
            dispose(c1634030sVy);
        }
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        if (this.disposed) {
            return;
        }
        synchronized (this) {
            if (this.disposed) {
                return;
            }
            this.disposed = true;
            C1634030sVy<Disposable> c1634030sVy = this.resources;
            this.resources = null;
            dispose(c1634030sVy);
        }
    }

    public int size() {
        int i = 0;
        if (this.disposed) {
            return 0;
        }
        synchronized (this) {
            if (this.disposed) {
                return 0;
            }
            C1634030sVy<Disposable> c1634030sVy = this.resources;
            if (c1634030sVy != null) {
                i = c1634030sVy.LIZJ;
            }
            return i;
        }
    }

    @Override // X.InterfaceC1633950sVq
    public boolean remove(Disposable disposable) {
        if (delete(disposable)) {
            disposable.dispose();
            return true;
        }
        return false;
    }

    public CompositeDisposable(Disposable... disposableArr) {
        ObjectHelper.requireNonNull(disposableArr, "resources is null");
        this.resources = new C1634030sVy<>(disposableArr.length + 1, 0);
        for (Disposable disposable : disposableArr) {
            ObjectHelper.requireNonNull(disposable, "Disposable item is null");
            this.resources.LIZ(disposable);
        }
    }

    @Override // X.InterfaceC1633950sVq
    public boolean add(Disposable disposable) {
        ObjectHelper.requireNonNull(disposable, "d is null");
        if (!this.disposed) {
            synchronized (this) {
                if (!this.disposed) {
                    C1634030sVy<Disposable> c1634030sVy = this.resources;
                    if (c1634030sVy == null) {
                        c1634030sVy = new C1634030sVy<>();
                        this.resources = c1634030sVy;
                    }
                    c1634030sVy.LIZ(disposable);
                    return true;
                }
            }
        }
        disposable.dispose();
        return false;
    }

    @Override // X.InterfaceC1633950sVq
    public boolean delete(Disposable disposable) {
        ObjectHelper.requireNonNull(disposable, "Disposable item is null");
        if (this.disposed) {
            return false;
        }
        synchronized (this) {
            if (this.disposed) {
                return false;
            }
            C1634030sVy<Disposable> c1634030sVy = this.resources;
            if (c1634030sVy == null || !c1634030sVy.LIZIZ(disposable)) {
                return false;
            }
            return true;
        }
    }

    public CompositeDisposable(Iterable<? extends Disposable> iterable) {
        ObjectHelper.requireNonNull(iterable, "resources is null");
        this.resources = new C1634030sVy<>();
        for (Disposable disposable : iterable) {
            ObjectHelper.requireNonNull(disposable, "Disposable item is null");
            this.resources.LIZ(disposable);
        }
    }

    public boolean addAll(Disposable... disposableArr) {
        ObjectHelper.requireNonNull(disposableArr, "ds is null");
        if (!this.disposed) {
            synchronized (this) {
                if (!this.disposed) {
                    C1634030sVy<Disposable> c1634030sVy = this.resources;
                    if (c1634030sVy == null) {
                        c1634030sVy = new C1634030sVy<>(disposableArr.length + 1, 0);
                        this.resources = c1634030sVy;
                    }
                    for (Disposable disposable : disposableArr) {
                        ObjectHelper.requireNonNull(disposable, "d is null");
                        c1634030sVy.LIZ(disposable);
                    }
                    return true;
                }
            }
        }
        for (Disposable disposable2 : disposableArr) {
            disposable2.dispose();
        }
        return false;
    }

    public void dispose(C1634030sVy<Disposable> c1634030sVy) throws Throwable {
        if (c1634030sVy == null) {
            return;
        }
        ArrayList arrayList = null;
        for (Disposable disposable : c1634030sVy.LJ) {
            if (disposable instanceof Disposable) {
                try {
                    disposable.dispose();
                } catch (Throwable th) {
                    C19882812k3.LIZ(th);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(th);
                }
            }
        }
        if (arrayList != null) {
            if (arrayList.size() == 1) {
                throw ExceptionHelper.wrapOrThrow((Throwable) arrayList.get(0));
            }
            throw new CompositeException(arrayList);
        }
    }
}
