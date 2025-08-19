package com.ss.android.ugc.aweme.shortvideo.ui.common.utils;

import X.C0SRB;
import X.C0T51;
import X.C1921130zz2;
import X.C758940Tj7;
import X.C759820TkX;
import X.C761470TnC;
import X.C761480TnD;
import X.C761500TnF;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.jingxuan.JingXuanVideoPublishRoot;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.PublishPageParams;
import com.ss.android.ugc.aweme.shortvideo.ui.common.floatmanager.FloatManager;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.BasePublishRootScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.ImagesPublishRootScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.SingleVideoPublishRootScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.SlidesPublishRootScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.SolidImagesPublishRootScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.SolidSingleVideoPublishRootScene;
import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.SolidSlidesPublishRootScene;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes11.dex */
public final class PublishRootSceneFactory {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static C761480TnD LIZ(final ObjectContainer diContainer, final PublishPageParams pageParams, C761500TnF saveStateManager, FloatManager floatManager, C759820TkX navigatorManager, C758940Tj7 keyboardWatcher, LoginManager loginManager) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(pageParams, "pageParams");
        Intrinsics.checkNotNullParameter(saveStateManager, "saveStateManager");
        Intrinsics.checkNotNullParameter(floatManager, "floatManager");
        Intrinsics.checkNotNullParameter(navigatorManager, "navigatorManager");
        Intrinsics.checkNotNullParameter(keyboardWatcher, "keyboardWatcher");
        Intrinsics.checkNotNullParameter(loginManager, "loginManager");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        final C761470TnC c761470TnC = new C761470TnC(pageParams, saveStateManager, floatManager, navigatorManager, keyboardWatcher, loginManager, new C0SRB());
        C0T51.LIZ(pageParams.a, new Function1<String, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishRootSceneFactory$build$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v0, types: [T, com.ss.android.ugc.aweme.jingxuan.JingXuanVideoPublishRoot] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                T slidesPublishRootScene;
                T imagesPublishRootScene;
                T singleVideoPublishRootScene;
                String it = str;
                Intrinsics.checkNotNullParameter(it, "it");
                switch (it.hashCode()) {
                    case -2142067260:
                        if (it.equals("single_video")) {
                            objectRef.element = SingleVideoPublishRootScene.class;
                            Ref.ObjectRef<BasePublishRootScene> objectRef3 = objectRef2;
                            if (C1921130zz2.LIZ(pageParams)) {
                                singleVideoPublishRootScene = new SolidSingleVideoPublishRootScene(diContainer, c761470TnC);
                            } else {
                                singleVideoPublishRootScene = new SingleVideoPublishRootScene(diContainer, c761470TnC);
                            }
                            objectRef3.element = singleVideoPublishRootScene;
                            break;
                        }
                        break;
                    case -1788063077:
                        if (it.equals("image_group")) {
                            objectRef.element = ImagesPublishRootScene.class;
                            Ref.ObjectRef<BasePublishRootScene> objectRef4 = objectRef2;
                            if (C1921130zz2.LIZ(pageParams)) {
                                imagesPublishRootScene = new SolidImagesPublishRootScene(diContainer, c761470TnC);
                            } else {
                                imagesPublishRootScene = new ImagesPublishRootScene(diContainer, c761470TnC);
                            }
                            objectRef4.element = imagesPublishRootScene;
                            break;
                        }
                        break;
                    case -899647262:
                        if (it.equals("slides")) {
                            objectRef.element = SlidesPublishRootScene.class;
                            Ref.ObjectRef<BasePublishRootScene> objectRef5 = objectRef2;
                            if (C1921130zz2.LIZ(pageParams)) {
                                slidesPublishRootScene = new SolidSlidesPublishRootScene(diContainer, c761470TnC);
                            } else {
                                slidesPublishRootScene = new SlidesPublishRootScene(diContainer, c761470TnC);
                            }
                            objectRef5.element = slidesPublishRootScene;
                            break;
                        }
                        break;
                    case 2000927522:
                        if (it.equals("jingxuan")) {
                            objectRef.element = JingXuanVideoPublishRoot.class;
                            objectRef2.element = new JingXuanVideoPublishRoot(diContainer, c761470TnC);
                            break;
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        });
        T t2 = objectRef.element;
        Intrinsics.checkNotNull(t2);
        T t3 = objectRef2.element;
        Intrinsics.checkNotNull(t3);
        return new C761480TnD((Class) t2, (BasePublishRootScene) t3);
    }
}
