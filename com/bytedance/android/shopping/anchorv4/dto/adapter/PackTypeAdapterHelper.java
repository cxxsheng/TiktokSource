package com.bytedance.android.shopping.anchorv4.dto.adapter;

import X.C0DZH;
import com.bytedance.android.ec.model.video.UrlModel;
import com.bytedance.android.ecom.arch.slice.BaseSlice;
import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS480S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes53.dex */
public final class PackTypeAdapterHelper {
    public static final /* synthetic */ int LJ = 0;
    public final Gson LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    public final TypeAdapter<IAction> LIZ() {
        return (TypeAdapter) this.LIZLLL.getValue();
    }

    public final ComponentDTO LIZLLL(JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        return (ComponentDTO) LJ(reader);
    }

    public static UrlModel LJI(JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        return (UrlModel) C0DZH.LJI(reader, new ALambdaS838S0100000_7(reader, 379));
    }

    public final HashMap<String, Object> LIZIZ(JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        HashMap<String, Object> mapLJFF = C0DZH.LJFF(reader, false, new ALambdaS480S0200000_7(this, reader, 59));
        if (!(mapLJFF instanceof HashMap)) {
            return null;
        }
        return mapLJFF;
    }

    public final HashMap<String, Object> LIZJ(JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        return C0DZH.LJFF(reader, true, new ALambdaS480S0200000_7(this, reader, 60));
    }

    public final HashMap<String, String> LJFF(JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        return (HashMap) ((TypeAdapter) this.LIZIZ.getValue()).com_squareup_wire_DefaultValueMessageTypeAdapter__read$___twin___(reader);
    }

    public PackTypeAdapterHelper(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.LIZ = gson;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 374));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 375));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 373));
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.Boolean] */
    public final ISlice LJ(final JsonReader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef5 = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef6 = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef7 = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef8 = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef9 = new Ref.ObjectRef();
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.ObjectRef objectRef10 = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef11 = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef12 = new Ref.ObjectRef();
        objectRef12.element = Boolean.FALSE;
        final Ref.ObjectRef objectRef13 = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef14 = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef15 = new Ref.ObjectRef();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        final Ref.ObjectRef objectRef16 = new Ref.ObjectRef();
        return (ISlice) C0DZH.LJI(reader, new Function0<BaseSlice>() { // from class: com.bytedance.android.shopping.anchorv4.dto.adapter.PackTypeAdapterHelper$readISlice$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Code restructure failed: missing block: B:82:0x023d, code lost:
            
                if (r1.equals("Template") == false) goto L79;
             */
            /* JADX WARN: Code restructure failed: missing block: B:85:0x0246, code lost:
            
                if (r1.equals("Lynx") == false) goto L79;
             */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v109, types: [T, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r0v113, types: [T, java.lang.String] */
            /* JADX WARN: Type inference failed for: r0v117, types: [T, java.util.List] */
            /* JADX WARN: Type inference failed for: r0v121, types: [T, java.lang.String] */
            /* JADX WARN: Type inference failed for: r0v125, types: [T, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r0v129, types: [T, java.util.HashMap] */
            /* JADX WARN: Type inference failed for: r0v50, types: [T, java.lang.String] */
            /* JADX WARN: Type inference failed for: r0v54, types: [T, java.lang.Boolean] */
            /* JADX WARN: Type inference failed for: r0v58, types: [T, java.util.HashMap] */
            /* JADX WARN: Type inference failed for: r0v64, types: [T, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r0v86, types: [T, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r0v90, types: [T, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r0v95, types: [T, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r0v99, types: [T, java.util.HashMap] */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ com.bytedance.android.ecom.arch.slice.BaseSlice invoke() {
                /*
                    Method dump skipped, instructions count: 900
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.shopping.anchorv4.dto.adapter.PackTypeAdapterHelper$readISlice$1.invoke():java.lang.Object");
            }
        });
    }
}
