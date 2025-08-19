package com.ss.android.ugc.aweme.services.social.composer.slabs;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.services.composer.common.LandingStrategyDsl;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.ugc.aweme.creation.LandingStrategy;
import java.io.Serializable;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use PublishComposer instead", replaceWith = @ReplaceWith(expression = "PublishComposer", imports = {}))
/* loaded from: classes5.dex */
public final class PublishConfig implements Slab, Serializable {
    public Anchor anchor;
    public DualCamera dualCamera;

    @SerializedName("landing_strategy")
    public LandingStrategy landingStrategy;
    public Permission permission;
    public Text text;

    public final Anchor getAnchor() {
        return this.anchor;
    }

    public final DualCamera getDualCamera() {
        return this.dualCamera;
    }

    public final LandingStrategy getLandingStrategy() {
        return this.landingStrategy;
    }

    public final Permission getPermission() {
        return this.permission;
    }

    public final Text getText() {
        return this.text;
    }

    public final void setDualCamera(DualCamera dualCamera) {
        this.dualCamera = dualCamera;
    }

    public final CommonAnchor anchor(Function1<? super CommonAnchor, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        CommonAnchor commonAnchor = new CommonAnchor();
        initSlab(commonAnchor, init);
        return commonAnchor;
    }

    public final Anchor commerceAnchor(Function1<? super CommerceAnchor, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        CommerceAnchor commerceAnchor = new CommerceAnchor();
        initSlab(commerceAnchor, init);
        return commerceAnchor;
    }

    public final DualCamera dualCamera(Function1<? super DualCamera, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        DualCamera dualCamera = new DualCamera();
        initSlab(dualCamera, init);
        return dualCamera;
    }

    public final LandingStrategy landingStrategy(Function1<? super LandingStrategyDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        LandingStrategyDsl landingStrategyDsl = new LandingStrategyDsl();
        init.invoke(landingStrategyDsl);
        this.landingStrategy = landingStrategyDsl;
        return landingStrategyDsl;
    }

    public final Anchor miniappAnchor(Function1<? super MiniAppAnchor, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        MiniAppAnchor miniAppAnchor = new MiniAppAnchor();
        initSlab(miniAppAnchor, init);
        return miniAppAnchor;
    }

    public final Permission permission(Function1<? super Permission, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        Permission permission = new Permission();
        initSlab(permission, init);
        return permission;
    }

    public final Anchor playlistAnchor(Function1<? super PlaylistAnchor, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        PlaylistAnchor playlistAnchor = new PlaylistAnchor();
        initSlab(playlistAnchor, init);
        return playlistAnchor;
    }

    public final Text text(Function1<? super Text, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        Text text = new Text();
        initSlab(text, init);
        return text;
    }

    private final <T extends Slab> T initSlab(T t2, Function1<? super T, Unit> function1) {
        function1.invoke(t2);
        if (t2 instanceof Text) {
            this.text = (Text) t2;
        } else {
            if (t2 instanceof Anchor) {
                this.anchor = (Anchor) t2;
                return t2;
            }
            if (t2 instanceof Permission) {
                this.permission = (Permission) t2;
                return t2;
            }
            if (t2 instanceof DualCamera) {
                this.dualCamera = (DualCamera) t2;
                return t2;
            }
        }
        return t2;
    }
}
