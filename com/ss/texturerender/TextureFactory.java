package com.ss.texturerender;

import android.opengl.GLES20;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.texturerender.Texture;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes47.dex */
public class TextureFactory implements Texture.OnTextureReturnListener {
    public TextureRenderer mTextureRenderer;
    public ArrayList<ITexture> mTextures = new ArrayList<>();

    public void release() {
        synchronized (this.mTextures) {
            Iterator<ITexture> it = this.mTextures.iterator();
            while (it.hasNext()) {
                ((Texture) it.next()).release();
                it.remove();
            }
        }
    }

    public TextureFactory(TextureRenderer textureRenderer) {
        this.mTextureRenderer = textureRenderer;
    }

    public static int loadTexture(int i) {
        int[] iArr = new int[1];
        GLES20.glGenTextures(1, iArr, 0);
        int i2 = iArr[0];
        if (i2 != 0) {
            GLES20.glBindTexture(i, i2);
            GLES20.glTexParameteri(i, 10242, 33071);
            GLES20.glTexParameteri(i, 10243, 33071);
            if (i == 36197 && DeviceManager.isVRDevice()) {
                GLES20.glTexParameteri(i, 10241, 9728);
                GLES20.glTexParameteri(i, 10240, 9728);
            } else {
                GLES20.glTexParameteri(i, 10241, 9729);
                GLES20.glTexParameteri(i, 10240, 9729);
            }
            return iArr[0];
        }
        throw new RuntimeException("Error gen texture.");
    }

    @Override // com.ss.texturerender.Texture.OnTextureReturnListener
    public void onTextureReturn(ITexture iTexture) {
        synchronized (this.mTextures) {
            if (((Texture) iTexture).getForbidTextureReuse() > 0) {
                TextureRenderer textureRenderer = this.mTextureRenderer;
                if (textureRenderer != null) {
                    int iTexType = textureRenderer.texType();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("release texture = ");
                    sb.append(iTexture);
                    TextureRenderLog.i(iTexType, "TextureFactory", StringBuilderCache.release(sb));
                }
                ((Texture) iTexture).release();
            } else {
                TextureRenderer textureRenderer2 = this.mTextureRenderer;
                if (textureRenderer2 != null) {
                    int iTexType2 = textureRenderer2.texType();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("add texture = ");
                    sb2.append(iTexture);
                    sb2.append("size = ");
                    sb2.append(this.mTextures.size());
                    TextureRenderLog.i(iTexType2, "TextureFactory", StringBuilderCache.release(sb2));
                }
                this.mTextures.add(iTexture);
            }
        }
    }

    public ITexture createTexture(int i, int i2) {
        ITexture texture;
        synchronized (this.mTextures) {
            if (this.mTextures.size() > 0) {
                Iterator<ITexture> it = this.mTextures.iterator();
                while (it.hasNext()) {
                    texture = it.next();
                    if (texture.getTexTarget() == i) {
                        it.remove();
                        break;
                    }
                }
                texture = new Texture(loadTexture(i), i, this, i2);
            } else {
                texture = new Texture(loadTexture(i), i, this, i2);
            }
        }
        texture.addRef();
        return texture;
    }
}
