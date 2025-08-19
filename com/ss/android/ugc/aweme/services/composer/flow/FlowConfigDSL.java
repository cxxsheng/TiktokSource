package com.ss.android.ugc.aweme.services.composer.flow;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.social.composer.slabs.UiConfig;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class FlowConfigDSL extends FlowConfig implements Slab {
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator<FlowConfigDSL> CREATOR = new Creator();
    public static final Lazy<List<Field>> FIELDS$delegate = LazyKt__LazyJVMKt.lazy((FlowConfigDSL$Companion$FIELDS$2) new Function0<List<? extends Field>>() { // from class: com.ss.android.ugc.aweme.services.composer.flow.FlowConfigDSL$Companion$FIELDS$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends Field> invoke() throws SecurityException {
            ArrayList arrayList = new ArrayList();
            invoke$getAllFields(arrayList, FlowConfig.class);
            List<? extends Field> listDistinct = CollectionsKt___CollectionsKt.distinct(arrayList);
            Iterator<T> it = listDistinct.iterator();
            while (it.hasNext()) {
                ((AccessibleObject) it.next()).setAccessible(true);
            }
            return listDistinct;
        }

        public static final void invoke$getAllFields(List<Field> list, Class<?> cls) {
            Field[] declaredFields = cls.getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
            CollectionsKt__MutableCollectionsKt.addAll(list, declaredFields);
        }
    });

    public static final class Creator implements Parcelable.Creator<FlowConfigDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FlowConfigDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new FlowConfigDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FlowConfigDSL[] newArray(int i) {
            return new FlowConfigDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.FlowConfig, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.FlowConfig, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public static final class Companion {
        public final List<Field> getFIELDS() {
            return FlowConfigDSL.FIELDS$delegate.getValue();
        }
    }

    public FlowConfigDSL() {
        super(null, null, null, null, null, null, null);
    }

    public final FlowAlbum album(Function1<? super FlowAlbumDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FlowAlbumDSL flowAlbumDSL = new FlowAlbumDSL();
        init.invoke(flowAlbumDSL);
        setFlowAlbum(flowAlbumDSL);
        return flowAlbumDSL;
    }

    public final AlbumEditMode albumEditMode(Function1<? super AlbumEditModeDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        AlbumEditModeDSL albumEditModeDSL = new AlbumEditModeDSL();
        init.invoke(albumEditModeDSL);
        setAlbumEditMode(albumEditModeDSL);
        return albumEditModeDSL;
    }

    public final FlowCamera camera(Function1<? super FlowCameraDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FlowCameraDSL flowCameraDSL = new FlowCameraDSL();
        init.invoke(flowCameraDSL);
        setFlowCamera(flowCameraDSL);
        return flowCameraDSL;
    }

    public final FlowEditor editor(Function1<? super FlowEditorDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FlowEditorDSL flowEditorDSL = new FlowEditorDSL();
        init.invoke(flowEditorDSL);
        setFlowEditor(flowEditorDSL);
        return flowEditorDSL;
    }

    public final FlowPublish publish(Function1<? super FlowPublishDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FlowPublishDSL flowPublishDSL = new FlowPublishDSL();
        init.invoke(flowPublishDSL);
        setFlowPublish(flowPublishDSL);
        return flowPublishDSL;
    }

    @Deprecated(message = "兼容老逻辑暂时放这里，不要用", replaceWith = @ReplaceWith(expression = "flowConfig->album,camera,editor", imports = {}))
    public final UiConfig uiConfig(Function1<? super UiConfig, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        UiConfigDSL uiConfigDSL = new UiConfigDSL();
        init.invoke(uiConfigDSL);
        setUiConfig(uiConfigDSL);
        return uiConfigDSL;
    }

    public final void copyFrom(FlowConfig flowConfig) {
        if (flowConfig == null) {
            return;
        }
        for (Field field : Companion.getFIELDS()) {
            try {
                field.set(this, field.get(flowConfig));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.com13.flo.FlowConfigDSL", "copyFrom", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
