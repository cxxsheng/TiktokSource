package com.ss.android.ugc.aweme.im.business.chat.msgcell;

import X.C304350Bpe;
import X.C582180Mlh;
import X.InterfaceC1713580uaH;
import X.InterfaceC1720030ukg;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.im.core.model.Message;
import java.util.List;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes29.dex */
public interface AdapterController<T> {
    void LIZ(String str, int i, Function0 function0);

    C304350Bpe LIZIZ();

    int LIZJ(int i);

    void LIZLLL(Function1 function1, boolean z);

    void LJ(InterfaceC1713580uaH interfaceC1713580uaH);

    void LJFF(RecyclerView.AdapterDataObserver adapterDataObserver);

    void LJI(int i, int i2, Boolean bool, String str);

    Message LJII(int i);

    void LJIIIIZZ(int i, int i2, String str);

    void LJIIIZ(int i, String str);

    void LJIIJ(int i, List<? extends T> list);

    void LJIIJJI(int i, String str);

    void LJIIL(List<? extends T> list);

    void LJIILIIL(C582180Mlh c582180Mlh);

    void LJIILJJIL(RecyclerView.AdapterDataObserver adapterDataObserver);

    Message LJIILL(int i, TypeEnum typeEnum);

    List<T> LJIILLIIL(TypeEnum typeEnum);

    void LJIIZILJ(int i, int i2, Boolean bool, String str);

    boolean LJIJ(Object obj);

    int LJIJI(TypeEnum typeEnum);

    int LJIJJ(T t2, TypeEnum typeEnum);

    void LJIJJLI(int i, Message message);

    void clear();

    boolean contains(T t2);

    RecyclerView.Adapter<?> getAdapter();

    Map<String, InterfaceC1720030ukg> getCellShowMap();

    boolean isEmpty();

    void onDestroy();

    void onHidden(boolean z);

    void onResume();

    int switchPositionInAdapter(int i);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes6.dex */
    public static final class TypeEnum {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ TypeEnum[] $VALUES;
        public static final TypeEnum IN_ADAPTER;
        public static final TypeEnum IN_MEMORY;

        public static EnumEntries<TypeEnum> getEntries() {
            return $ENTRIES;
        }

        public static TypeEnum[] values() {
            return (TypeEnum[]) $VALUES.clone();
        }

        static {
            TypeEnum typeEnum = new TypeEnum("IN_MEMORY", 0);
            IN_MEMORY = typeEnum;
            TypeEnum typeEnum2 = new TypeEnum("IN_ADAPTER", 1);
            IN_ADAPTER = typeEnum2;
            TypeEnum[] typeEnumArr = {typeEnum, typeEnum2};
            $VALUES = typeEnumArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeEnumArr);
        }

        public static TypeEnum valueOf(String str) {
            return (TypeEnum) Enum.valueOf(TypeEnum.class, str);
        }

        public TypeEnum(String str, int i) {
        }
    }
}
