package com.ss.android.ugc.aweme.publish;

import com.ss.ugc.aweme.creative.PublishSafeModel;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;

/* loaded from: classes50.dex */
public final class UtilFunsKt {
    public static final void LIZIZ(MutablePropertyReference0Impl mutablePropertyReference0Impl, MutablePropertyReference0Impl mutablePropertyReference0Impl2) {
        long jLongValue;
        Long l = (Long) mutablePropertyReference0Impl.get();
        long jLongValue2 = -1;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = -1;
        }
        Long l2 = (Long) mutablePropertyReference0Impl2.get();
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        }
        Long lValueOf = Long.valueOf(Math.max(jLongValue, jLongValue2));
        if (lValueOf.longValue() <= 0) {
            lValueOf = null;
        }
        mutablePropertyReference0Impl.set(lValueOf);
    }

    public static final void LIZ(final PublishSafeModel publishSafeModel, final PublishSafeModel other) {
        Intrinsics.checkNotNullParameter(publishSafeModel, "<this>");
        Intrinsics.checkNotNullParameter(other, "other");
        LIZIZ(new MutablePropertyReference0Impl(publishSafeModel) { // from class: com.ss.android.ugc.aweme.publish.UtilFunsKt$updateBy$1
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((PublishSafeModel) this.receiver).getEnterEditPageTime();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((PublishSafeModel) this.receiver).setEnterEditPageTime((Long) obj);
            }
        }, new MutablePropertyReference0Impl(other) { // from class: com.ss.android.ugc.aweme.publish.UtilFunsKt$updateBy$2
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((PublishSafeModel) this.receiver).getEnterEditPageTime();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((PublishSafeModel) this.receiver).setEnterEditPageTime((Long) obj);
            }
        });
        LIZIZ(new MutablePropertyReference0Impl(publishSafeModel) { // from class: com.ss.android.ugc.aweme.publish.UtilFunsKt$updateBy$3
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((PublishSafeModel) this.receiver).getEnterPublishPageTime();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((PublishSafeModel) this.receiver).setEnterPublishPageTime((Long) obj);
            }
        }, new MutablePropertyReference0Impl(other) { // from class: com.ss.android.ugc.aweme.publish.UtilFunsKt$updateBy$4
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((PublishSafeModel) this.receiver).getEnterPublishPageTime();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((PublishSafeModel) this.receiver).setEnterPublishPageTime((Long) obj);
            }
        });
        LIZIZ(new MutablePropertyReference0Impl(publishSafeModel) { // from class: com.ss.android.ugc.aweme.publish.UtilFunsKt$updateBy$5
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((PublishSafeModel) this.receiver).getClickStoryPublishBtnTime();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((PublishSafeModel) this.receiver).setClickStoryPublishBtnTime((Long) obj);
            }
        }, new MutablePropertyReference0Impl(other) { // from class: com.ss.android.ugc.aweme.publish.UtilFunsKt$updateBy$6
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((PublishSafeModel) this.receiver).getClickStoryPublishBtnTime();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((PublishSafeModel) this.receiver).setClickStoryPublishBtnTime((Long) obj);
            }
        });
        LIZIZ(new MutablePropertyReference0Impl(publishSafeModel) { // from class: com.ss.android.ugc.aweme.publish.UtilFunsKt$updateBy$7
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((PublishSafeModel) this.receiver).getClickSaveDraftBtnTime();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((PublishSafeModel) this.receiver).setClickSaveDraftBtnTime((Long) obj);
            }
        }, new MutablePropertyReference0Impl(other) { // from class: com.ss.android.ugc.aweme.publish.UtilFunsKt$updateBy$8
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((PublishSafeModel) this.receiver).getClickSaveDraftBtnTime();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((PublishSafeModel) this.receiver).setClickSaveDraftBtnTime((Long) obj);
            }
        });
        LIZIZ(new MutablePropertyReference0Impl(publishSafeModel) { // from class: com.ss.android.ugc.aweme.publish.UtilFunsKt$updateBy$9
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((PublishSafeModel) this.receiver).getClickPublishBtnTime();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((PublishSafeModel) this.receiver).setClickPublishBtnTime((Long) obj);
            }
        }, new MutablePropertyReference0Impl(other) { // from class: com.ss.android.ugc.aweme.publish.UtilFunsKt$updateBy$10
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((PublishSafeModel) this.receiver).getClickPublishBtnTime();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((PublishSafeModel) this.receiver).setClickPublishBtnTime((Long) obj);
            }
        });
        LIZIZ(new MutablePropertyReference0Impl(publishSafeModel) { // from class: com.ss.android.ugc.aweme.publish.UtilFunsKt$updateBy$11
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((PublishSafeModel) this.receiver).getPrePublishTaskStartTime();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((PublishSafeModel) this.receiver).setPrePublishTaskStartTime((Long) obj);
            }
        }, new MutablePropertyReference0Impl(other) { // from class: com.ss.android.ugc.aweme.publish.UtilFunsKt$updateBy$12
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((PublishSafeModel) this.receiver).getPrePublishTaskStartTime();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((PublishSafeModel) this.receiver).setPrePublishTaskStartTime((Long) obj);
            }
        });
        LIZIZ(new MutablePropertyReference0Impl(publishSafeModel) { // from class: com.ss.android.ugc.aweme.publish.UtilFunsKt$updateBy$13
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((PublishSafeModel) this.receiver).getPreSyntheticTaskStartTime();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((PublishSafeModel) this.receiver).setPreSyntheticTaskStartTime((Long) obj);
            }
        }, new MutablePropertyReference0Impl(other) { // from class: com.ss.android.ugc.aweme.publish.UtilFunsKt$updateBy$14
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((PublishSafeModel) this.receiver).getPreSyntheticTaskStartTime();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((PublishSafeModel) this.receiver).setPreSyntheticTaskStartTime((Long) obj);
            }
        });
        LIZIZ(new MutablePropertyReference0Impl(publishSafeModel) { // from class: com.ss.android.ugc.aweme.publish.UtilFunsKt$updateBy$15
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((PublishSafeModel) this.receiver).getPublishTaskStartTime();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((PublishSafeModel) this.receiver).setPublishTaskStartTime((Long) obj);
            }
        }, new MutablePropertyReference0Impl(other) { // from class: com.ss.android.ugc.aweme.publish.UtilFunsKt$updateBy$16
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((PublishSafeModel) this.receiver).getPublishTaskStartTime();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((PublishSafeModel) this.receiver).setPublishTaskStartTime((Long) obj);
            }
        });
        LIZIZ(new MutablePropertyReference0Impl(publishSafeModel) { // from class: com.ss.android.ugc.aweme.publish.UtilFunsKt$updateBy$17
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((PublishSafeModel) this.receiver).getPublishTaskUploadFinishTime();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((PublishSafeModel) this.receiver).setPublishTaskUploadFinishTime((Long) obj);
            }
        }, new MutablePropertyReference0Impl(other) { // from class: com.ss.android.ugc.aweme.publish.UtilFunsKt$updateBy$18
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((PublishSafeModel) this.receiver).getPublishTaskUploadFinishTime();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((PublishSafeModel) this.receiver).setPublishTaskUploadFinishTime((Long) obj);
            }
        });
        LIZIZ(new MutablePropertyReference0Impl(publishSafeModel) { // from class: com.ss.android.ugc.aweme.publish.UtilFunsKt$updateBy$19
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((PublishSafeModel) this.receiver).getPublishTaskCreateAwemeStartTime();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((PublishSafeModel) this.receiver).setPublishTaskCreateAwemeStartTime((Long) obj);
            }
        }, new MutablePropertyReference0Impl(other) { // from class: com.ss.android.ugc.aweme.publish.UtilFunsKt$updateBy$20
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((PublishSafeModel) this.receiver).getPublishTaskCreateAwemeStartTime();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((PublishSafeModel) this.receiver).setPublishTaskCreateAwemeStartTime((Long) obj);
            }
        });
        LIZIZ(new MutablePropertyReference0Impl(publishSafeModel) { // from class: com.ss.android.ugc.aweme.publish.UtilFunsKt$updateBy$21
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((PublishSafeModel) this.receiver).getPublishTaskFinishTime();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((PublishSafeModel) this.receiver).setPublishTaskFinishTime((Long) obj);
            }
        }, new MutablePropertyReference0Impl(other) { // from class: com.ss.android.ugc.aweme.publish.UtilFunsKt$updateBy$22
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((PublishSafeModel) this.receiver).getPublishTaskFinishTime();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((PublishSafeModel) this.receiver).setPublishTaskFinishTime((Long) obj);
            }
        });
        LIZIZ(new MutablePropertyReference0Impl(publishSafeModel) { // from class: com.ss.android.ugc.aweme.publish.UtilFunsKt$updateBy$23
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((PublishSafeModel) this.receiver).getAppRestartRecoverPublishTaskTime();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((PublishSafeModel) this.receiver).setAppRestartRecoverPublishTaskTime((Long) obj);
            }
        }, new MutablePropertyReference0Impl(other) { // from class: com.ss.android.ugc.aweme.publish.UtilFunsKt$updateBy$24
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((PublishSafeModel) this.receiver).getAppRestartRecoverPublishTaskTime();
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((PublishSafeModel) this.receiver).setAppRestartRecoverPublishTaskTime((Long) obj);
            }
        });
    }
}
