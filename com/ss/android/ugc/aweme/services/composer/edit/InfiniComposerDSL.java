package com.ss.android.ugc.aweme.services.composer.edit;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.editor.EditorComposerCompat;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.EditorInstance;
import com.ss.ugc.aweme.effect.EditorEffect;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class InfiniComposerDSL extends EditorComposerCompat implements Slab {
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator<InfiniComposerDSL> CREATOR = new Creator();
    public static final Lazy<List<Field>> FIELDS$delegate = LazyKt__LazyJVMKt.lazy((InfiniComposerDSL$Companion$FIELDS$2) new Function0<List<? extends Field>>() { // from class: com.ss.android.ugc.aweme.services.composer.edit.InfiniComposerDSL$Companion$FIELDS$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends Field> invoke() throws SecurityException {
            ArrayList arrayList = new ArrayList();
            invoke$getAllFields(arrayList, InfiniComposerDSL.class);
            List<? extends Field> listDistinct = CollectionsKt___CollectionsKt.distinct(arrayList);
            Iterator<T> it = listDistinct.iterator();
            while (it.hasNext()) {
                ((AccessibleObject) it.next()).setAccessible(true);
            }
            return listDistinct;
        }

        public static final void invoke$getAllFields(List<Field> list, Class<?> cls) {
            if (Intrinsics.areEqual(cls, EditorComposer.class)) {
                Field[] declaredFields = cls.getDeclaredFields();
                Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
                CollectionsKt__MutableCollectionsKt.addAll(list, declaredFields);
                return;
            }
            Field[] declaredFields2 = cls.getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields2, "getDeclaredFields(...)");
            CollectionsKt__MutableCollectionsKt.addAll(list, declaredFields2);
            Class<? super Object> superclass = cls.getSuperclass();
            if (superclass != null) {
                invoke$getAllFields(list, superclass);
            }
        }
    });

    public static final class Creator implements Parcelable.Creator<InfiniComposerDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InfiniComposerDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new InfiniComposerDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final InfiniComposerDSL[] newArray(int i) {
            return new InfiniComposerDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.editor.EditorComposerCompat, com.ss.ugc.aweme.EditorComposer, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public static final class Companion {
        public final List<Field> getFIELDS() {
            return InfiniComposerDSL.FIELDS$delegate.getValue();
        }
    }

    public final EditorEffect effect(Function1<? super EditorEffectDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        EditorEffectDSL editorEffectDSL = new EditorEffectDSL();
        init.invoke(editorEffectDSL);
        setEffect(editorEffectDSL);
        return editorEffectDSL;
    }

    public final GlobalStickersConfigCompat globalStickers(Function1<? super GlobalStickersConfigDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        GlobalStickersConfigDSL globalStickersConfigDSL = new GlobalStickersConfigDSL();
        init.invoke(globalStickersConfigDSL);
        setGlobalStickers(globalStickersConfigDSL);
        return globalStickersConfigDSL;
    }

    public final EditorInstance instance(Function1<? super EditorInstanceDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        EditorInstanceDSL editorInstanceDSL = new EditorInstanceDSL();
        init.invoke(editorInstanceDSL);
        getInstances().add(editorInstanceDSL);
        return editorInstanceDSL;
    }

    public final MusicCompat music(Function1<? super MusicDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        MusicDsl musicDsl = new MusicDsl();
        init.invoke(musicDsl);
        setMusic(musicDsl);
        return musicDsl;
    }

    public final void copyFrom(EditorComposer editorComposer) throws IllegalAccessException, IllegalArgumentException {
        if (editorComposer == null) {
            return;
        }
        for (Field field : Companion.getFIELDS()) {
            try {
                field.set(this, field.get(editorComposer));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.com13.edi.InfiniComposerDSL", "copyFrom", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
