package com.ss.android.ugc.aweme.closefriends.doublecamera.refactor.module.config;

import X.C0UTF;
import X.C781890Uf2;
import X.InterfaceC781940Uf7;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class AbstractDualCameraConfigAcquirer {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 390));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class DualCameraConfigType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ DualCameraConfigType[] $VALUES;
        public static final DualCameraConfigType DragViewStateConfig;
        public static final DualCameraConfigType DualCameraParamConfig;
        public final String value;

        public static EnumEntries<DualCameraConfigType> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static DualCameraConfigType[] values() {
            return (DualCameraConfigType[]) $VALUES.clone();
        }

        static {
            DualCameraConfigType dualCameraConfigType = new DualCameraConfigType("DragViewStateConfig", 0, "dragViewStateConfig");
            DragViewStateConfig = dualCameraConfigType;
            DualCameraConfigType dualCameraConfigType2 = new DualCameraConfigType("DualCameraParamConfig", 1, "dualCameraParamConfig");
            DualCameraParamConfig = dualCameraConfigType2;
            DualCameraConfigType[] dualCameraConfigTypeArr = {dualCameraConfigType, dualCameraConfigType2};
            $VALUES = dualCameraConfigTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(dualCameraConfigTypeArr);
        }

        public static DualCameraConfigType valueOf(String str) {
            return (DualCameraConfigType) Enum.valueOf(DualCameraConfigType.class, str);
        }

        public DualCameraConfigType(String str, int i, String str2) {
            this.value = str2;
        }
    }

    public List<C781890Uf2> LIZ() {
        return new ArrayList();
    }

    public final <T extends InterfaceC781940Uf7> T LIZIZ(C0UTF configPredictParams) {
        Object next;
        T t2;
        Intrinsics.checkNotNullParameter(configPredictParams, "configPredictParams");
        Iterator it = ((List) this.LIZ.getValue()).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C781890Uf2) next).LIZ.invoke(configPredictParams).booleanValue()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C781890Uf2 c781890Uf2 = (C781890Uf2) next;
        if (c781890Uf2 != null) {
            t2 = (T) c781890Uf2.LIZIZ;
        } else {
            t2 = null;
        }
        if (t2 instanceof InterfaceC781940Uf7) {
            return t2;
        }
        return null;
    }
}
