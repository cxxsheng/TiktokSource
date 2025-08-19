package com.bytedance.jedi.ext.adapter.multitype;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.jedi.ext.adapter.multitype.MultiTypeViewHolder;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes53.dex */
public interface ViewHolderFactoryRegistry<VH extends MultiTypeViewHolder<?>> {
    @Deprecated(message = "use register with typeMatcher, and call findItemViewType in getItemViewType")
    ViewHolderFactoryRegistry<VH> register(int i, Function2<? super Integer, ? super RecyclerView, Unit> function2, Function1<? super ViewGroup, ? extends VH> function1);

    ViewHolderFactoryRegistry<VH> register(Function1<? super Integer, Boolean> function1, Function2<? super Integer, ? super RecyclerView, Unit> function2, Function1<? super ViewGroup, ? extends VH> function12);

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ViewHolderFactoryRegistry register$default(ViewHolderFactoryRegistry viewHolderFactoryRegistry, int i, Function2 function2, Function1 function1, int i2, Object obj) {
            if (obj == null) {
                if ((i2 & 2) != 0) {
                    function2 = null;
                }
                return viewHolderFactoryRegistry.register(i, (Function2<? super Integer, ? super RecyclerView, Unit>) function2, function1);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: register");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ViewHolderFactoryRegistry register$default(ViewHolderFactoryRegistry viewHolderFactoryRegistry, Function1 function1, Function2 function2, Function1 function12, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    function1 = (AnonymousClass1) new Function1<Integer, Boolean>() { // from class: com.bytedance.jedi.ext.adapter.multitype.ViewHolderFactoryRegistry.register.1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Boolean invoke(Integer num) {
                            num.intValue();
                            return Boolean.TRUE;
                        }
                    };
                }
                if ((i & 2) != 0) {
                    function2 = null;
                }
                return viewHolderFactoryRegistry.register((Function1<? super Integer, Boolean>) function1, (Function2<? super Integer, ? super RecyclerView, Unit>) function2, function12);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: register");
        }
    }
}
