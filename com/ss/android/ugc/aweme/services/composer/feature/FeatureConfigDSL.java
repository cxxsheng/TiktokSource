package com.ss.android.ugc.aweme.services.composer.feature;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.composer.feature.album.PageAlbum;
import com.ss.android.ugc.aweme.services.composer.feature.album.PageAlbumDSL;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCameraDSL;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditorDSL;
import com.ss.android.ugc.aweme.services.composer.feature.preview.PagePreview;
import com.ss.android.ugc.aweme.services.composer.feature.preview.PagePreviewDSL;
import com.ss.android.ugc.aweme.services.composer.feature.publish.PagePublish;
import com.ss.android.ugc.aweme.services.composer.feature.publish.PagePublishDSL;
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

/* loaded from: classes33.dex */
public final class FeatureConfigDSL extends FeatureConfig implements Slab {
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator<FeatureConfigDSL> CREATOR = new Creator();
    public static final Lazy<List<Field>> FIELDS$delegate = LazyKt__LazyJVMKt.lazy((FeatureConfigDSL$Companion$FIELDS$2) new Function0<List<? extends Field>>() { // from class: com.ss.android.ugc.aweme.services.composer.feature.FeatureConfigDSL$Companion$FIELDS$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends Field> invoke() throws SecurityException {
            ArrayList arrayList = new ArrayList();
            invoke$getAllFields(arrayList, FeatureConfig.class);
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

    /* loaded from: classes5.dex */
    public static final class Creator implements Parcelable.Creator<FeatureConfigDSL> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureConfigDSL createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new FeatureConfigDSL();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final FeatureConfigDSL[] newArray(int i) {
            return new FeatureConfigDSL[i];
        }
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig, android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public static final class Companion {
        public final List<Field> getFIELDS() {
            return FeatureConfigDSL.FIELDS$delegate.getValue();
        }
    }

    public FeatureConfigDSL() {
        super(null, null, null, null, null, null);
    }

    public final PageAlbum album(Function1<? super PageAlbumDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        PageAlbumDSL pageAlbumDSL = new PageAlbumDSL();
        init.invoke(pageAlbumDSL);
        setPageAlbum(pageAlbumDSL);
        return pageAlbumDSL;
    }

    public final PageCamera camera(Function1<? super PageCameraDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        PageCameraDSL pageCameraDSL = new PageCameraDSL();
        init.invoke(pageCameraDSL);
        setPageCamera(pageCameraDSL);
        return pageCameraDSL;
    }

    public final PageEditor editor(Function1<? super PageEditorDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        PageEditorDSL pageEditorDSL = new PageEditorDSL();
        init.invoke(pageEditorDSL);
        setPageEditor(pageEditorDSL);
        return pageEditorDSL;
    }

    public final PagePreview preview(Function1<? super PagePreviewDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        PagePreviewDSL pagePreviewDSL = new PagePreviewDSL();
        init.invoke(pagePreviewDSL);
        setPagePreview(pagePreviewDSL);
        return pagePreviewDSL;
    }

    public final PagePublish publish(Function1<? super PagePublishDSL, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        PagePublishDSL pagePublishDSL = new PagePublishDSL();
        init.invoke(pagePublishDSL);
        setPagePublish(pagePublishDSL);
        return pagePublishDSL;
    }

    public final void copyFrom(FeatureConfig featureConfig) {
        if (featureConfig == null) {
            return;
        }
        for (Field field : Companion.getFIELDS()) {
            try {
                field.set(this, field.get(featureConfig));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser.com13.fea.FeatureConfigDSL", "copyFrom", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
