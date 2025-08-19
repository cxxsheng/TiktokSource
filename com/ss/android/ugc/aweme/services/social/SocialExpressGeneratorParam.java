package com.ss.android.ugc.aweme.services.social;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class SocialExpressGeneratorParam {
    public final ISocialVideoEditGenerator generator;
    public final StoryPublishInfo publishInfo;

    private Object[] getObjects() {
        return new Object[]{this.publishInfo, this.generator};
    }

    public final SocialExpressGeneratorParam copy(StoryPublishInfo publishInfo, ISocialVideoEditGenerator generator) {
        Intrinsics.checkNotNullParameter(publishInfo, "publishInfo");
        Intrinsics.checkNotNullParameter(generator, "generator");
        return new SocialExpressGeneratorParam(publishInfo, generator);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SocialExpressGeneratorParam) {
            return CheckNpe.checkEqual(((SocialExpressGeneratorParam) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SocialExpressGeneratorParam:%s,%s", getObjects());
    }

    public final ISocialVideoEditGenerator getGenerator() {
        return this.generator;
    }

    public final StoryPublishInfo getPublishInfo() {
        return this.publishInfo;
    }

    public SocialExpressGeneratorParam(StoryPublishInfo publishInfo, ISocialVideoEditGenerator generator) {
        Intrinsics.checkNotNullParameter(publishInfo, "publishInfo");
        Intrinsics.checkNotNullParameter(generator, "generator");
        this.publishInfo = publishInfo;
        this.generator = generator;
    }
}
