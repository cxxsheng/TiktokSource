package com.ss.texturerender;

/* loaded from: classes4.dex */
public class TextureRenderConfig {
    public static ITextureRenderPluginLoader gPluginLoader;

    public static String getValue(int i) {
        return i != 24 ? "" : "3.236.3";
    }

    public static ClassLoader getClassLoader(int i) {
        ITextureRenderPluginLoader iTextureRenderPluginLoader = gPluginLoader;
        if (iTextureRenderPluginLoader != null) {
            return iTextureRenderPluginLoader.loadPlugin(i);
        }
        return null;
    }

    public static void setClassLoaderCallback(ITextureRenderPluginLoader iTextureRenderPluginLoader) {
        TextureRenderLog.i(-1, "TR_TextureRenderConfig", "setClassLoaderCallback");
        gPluginLoader = iTextureRenderPluginLoader;
    }
}
